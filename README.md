# Real-Time Notification System for a Gaming Platform

A Spring Boot + Kotlin backend that delivers in-app notifications for game and social events
(level up, item acquired, challenge completed, friend request, friend accepted, new follower).
Users register and log in, choose which categories they want (Game / Social), and receive
notifications in real time over a Server-Sent Events (SSE) stream.

Game and social systems are simulated: REST endpoints publish events to Kafka, a listener consumes
them, checks the user's preferences and pushes the notification to the user's open stream.

## How it works

```
POST /me/simulate/...  ->  EventEmitter  ->  Kafka (game-topic / social-topic)
                                                   |
                                      Game/Social event listeners
                                                   |
                                  NotificationService (checks preferences)
                                                   |
                                  SseSender  ->  GET /me/notifications/stream
```

The project follows a hexagonal (ports and adapters) layout, packaged by feature:

| Package | Contents |
|---|---|
| `user` | Registration, login (BCrypt), JWT. Persisted in MongoDB. |
| `notification` | Domain, `NotificationService`, ports, Kafka listeners, SSE sender, preferences endpoint. |
| `game`, `social` | Event classes and the Kafka producer (`EventEmitter`). |
| `simulation` | Test-only endpoints that fire events for the logged-in user. |
| `config` | Security, Kafka topics. |

Each feature splits into `domain`, `application` (services and ports) and `adapter` (`inbound` and
`outbound`). The domain and application layers never import adapters.

## Requirements

- JDK 17 or newer
- Docker (for MongoDB and Kafka)
- Optional: Postman, or `curl`, for trying the API

The Gradle wrapper is included, so Gradle doesn't need to be installed.

## Setup

### 1. Start MongoDB and Kafka

```bash
docker compose up -d
```

This starts MongoDB on `localhost:27017` and Kafka on `localhost:9092`.
`docker compose ps` shows whether both are running; `docker compose down` stops them.

### 2. Set the JWT secret

The app refuses to start without `JWT_SECRET`. It signs login tokens, and it must be **at least
32 characters**. Never commit a real secret.

```bash
# macOS / Linux / WSL
export JWT_SECRET="change-me-to-a-long-random-string-32+"

# Windows PowerShell
$env:JWT_SECRET = "change-me-to-a-long-random-string-32+"
```

In IntelliJ, put it in the run configuration under **Environment variables** instead.

### 3. Run the app

```bash
./gradlew bootRun          # Windows: gradlew.bat bootRun
```

The API is now at `http://localhost:8080`.

### Configuration

| Environment variable | Default | Purpose |
|---|---|---|
| `JWT_SECRET` | none (required) | Key for signing JWTs, 32+ characters |
| `MONGODB_URI` | `mongodb://localhost:27017/codechallenge` | MongoDB connection |
| `KAFKA_SERVERS` | `localhost:9092` | Kafka bootstrap servers |

## API

Everything except `/auth/**` requires the header `Authorization: Bearer <token>`.

| Method | Path | Body / params | Description |
|---|---|---|---|
| POST | `/auth/register` | `{"username","password"}` | Create a user. `201`, or `409` if the username is taken. |
| POST | `/auth/login` | `{"username","password"}` | Returns `{"token": "..."}`. `401` for wrong credentials. |
| GET | `/me/notifications/stream` | none | SSE stream of your notifications. Keep it open. |
| PUT | `/me/preferences` | `{"type":"GAME"\|"SOCIAL","enabled":true\|false}` | Turn a category on or off. |
| POST | `/me/simulate/level-up` | `level` (default 15) | Fires a level-up event for you. |
| POST | `/me/simulate/item` | `name` (default Sword of Azeroth) | Fires an item-acquired event. |
| POST | `/me/simulate/challenge` | `name` (default Dragon Slayer) | Fires a challenge-completed event. |
| POST | `/me/simulate/friend-request` | `from` (default carol) | Player `from` sent **you** a friend request. |
| POST | `/me/simulate/friend-accepted` | `by` (default carol) | Player `by` accepted **your** request. |
| POST | `/me/simulate/follower` | `name` (default carol) | Player `name` started following you. |

The simulation endpoints stand in for a real game and social system, so they would not be exposed in
production.

## Try it end to end

Replace `$TOKEN` with the token from login. On Windows PowerShell use `curl.exe`, not `curl`
(which is an alias for something else), or use Postman.

```bash
# 1. Register and log in
curl -X POST localhost:8080/auth/register -H "Content-Type: application/json" \
     -d '{"username":"alice","password":"secret123"}'
curl -X POST localhost:8080/auth/login -H "Content-Type: application/json" \
     -d '{"username":"alice","password":"secret123"}'

# 2. In a second terminal, open the stream and leave it running (-N disables buffering)
curl -N -H "Authorization: Bearer $TOKEN" localhost:8080/me/notifications/stream

# 3. In the first terminal, trigger events
curl -X POST -H "Authorization: Bearer $TOKEN" "localhost:8080/me/simulate/level-up?level=15"
curl -X POST -H "Authorization: Bearer $TOKEN" "localhost:8080/me/simulate/item?name=Shield"
curl -X POST -H "Authorization: Bearer $TOKEN" localhost:8080/me/simulate/friend-request
```

Expected in the stream window:

```
You have reached level 15!
You have picked up Shield
Player 'carol' has sent you a friend request
```

### Testing preferences

```bash
# Turn Game notifications off
curl -X PUT localhost:8080/me/preferences -H "Authorization: Bearer $TOKEN" \
     -H "Content-Type: application/json" -d '{"type":"GAME","enabled":false}'

# No notification arrives for game events now, social events still do
curl -X POST -H "Authorization: Bearer $TOKEN" localhost:8080/me/simulate/level-up    # nothing
curl -X POST -H "Authorization: Bearer $TOKEN" localhost:8080/me/simulate/follower    # arrives

# Turn it back on
curl -X PUT localhost:8080/me/preferences -H "Authorization: Bearer $TOKEN" \
     -H "Content-Type: application/json" -d '{"type":"GAME","enabled":true}'
```

### Things worth checking

- Two users with two open streams: each only receives their own notifications.
- Any request without a token, or with a bad one, returns `401`.
- Registering the same username twice returns `409`.
- All six event types arrive with the preference on, and none with it off.

## Automated tests

```bash
./gradlew test
```

The unit tests need no Docker. `CodeChallengeApplicationTests` boots the whole application, so it needs
MongoDB, Kafka and `JWT_SECRET` available, as in the setup above.

## Known limitations

- **Preferences are in memory.** They reset when the app restarts.
- **Notifications are not stored.** If the user has no open stream, the notification is dropped. There
  is no history or read/unread state.
- **SSE connections live in one server's memory.** Running several instances would need a shared
  broker (for example Redis pub/sub) to reach the right one.
- **No retries or dead-letter topic** for failed Kafka messages.
- **Usernames are not protected by a unique index.** Two simultaneous registrations could race.
- **Login tokens last 1 hour** and there is no refresh or logout.

## Troubleshooting

| Symptom | Likely cause |
|---|---|
| App fails with `Could not resolve placeholder 'jwt.secret'` | `JWT_SECRET` is not set. |
| `WeakKeyException` on login | `JWT_SECRET` is shorter than 32 characters. |
| `ECONNREFUSED` on port 8080 | The app isn't running. |
| Mongo or Kafka connection errors at startup | Run `docker compose up -d` and check `docker compose ps`. |
| Stream opens but no notifications arrive | Check that the category is enabled, and that the stream and the simulate call use the same user's token. |
| `401` everywhere | Missing, malformed or expired token. Log in again. |
