# Current Cost Forwarder - Agent Guidance

## Prerequisites
- Java 17 (OpenJDK)
- Linux (Debian/Arch) or compatible container
- MQTT broker configured (Mosquitto recommended)
- CurrentCost sensor device (serial or USB)

## Build & Run Commands
```bash
# Clean and build
./gradlew clean build -x test

# Run tests
./gradlew test

# Run all tests with coverage verification
./gradlew testWithCoverage

# Build distributable zip
./gradlew zip

# Run application (via jar with dependencies)
java -jar build/libs/current-cost-forwarder-1.0.1-SNAPSHOT.jar \
  --broker-url=tcp://localhost:1883 \
  --broker-topic=metrics/current-cost/ \
  --device=/dev/ttyUSB0
```

## MQTT Configuration
- **Topic prefix**: Configurable via `--broker-topic` (default: `metrics/current-cost/`)
- **Topics**:
  - Watts: `metrics/current-cost/watts`
  - Temperature: `metrics/current-cost/temperature`
  - History: `metrics/current-cost/history`
- **Broker**: Configurable via `--broker-url` (required, no default)
- **Authentication**: Optional via `--broker-auth=true --broker-username=X --broker-password=Y`
- **Reconnect**: Automatically retries using `--broker-reconnect-timeout` (default: 5s)
- **Advanced topics**: You can override individual topics with `--broker-topic-watts`, `--broker-topic-temperature`, `--broker-topic-history`. These support `${sensor}`, `${id}`, and `${channel}` tokens.

## Runtime Options
- `--device` or `-d`: Device path (default: auto-detect first `/dev/ttyUSB*`)
- `--device-reconnect-timeout`: Time to wait before reconnecting device (default from CurrentCostReader)
- `--debug`: Debug level (0=no log, 1=INFO [default], 2=DEBUG, 3=TRACE)
- `--pid`: PID file path (default: `current-cost-forwarder.pid`)
- `--broker-data-dir`: Lock file directory (default: `/var/tmp/`)
- `--timeout`: Start/stop timeout (default: 60s)
- `--activate-console-forwarder`: Debug mode to print MQTT messages to console

## Test Commands
```bash
# Run specific test class
./gradlew test --tests "org.tensin.ccf.model.ForwarderTestCase"

# Run all tests
./gradlew test --info
```

## File Structure
- `src/main/java/org/tensin/ccf/` - Main application code
- `src/main/java/org/tensin/ccf/forwarder/` - Forwarder logic (MQTT, console)
- `src/main/java/org/tensin/ccf/model/` - CurrentCost message and history models
- `src/main/java/org/tensin/ccf/events/` - Event types (watts, temperature, history)
- `src/main/java/org/tensin/ccf/boot/` - Bootstrap and classpath booter
- `src/test/java/org/tensin/ccf/` - Unit tests
- `build/libs/` - Built jar files
- `src/main/resources/` - Log4j2.xml, DTD files

## Legacy Directories
- `src/monit/` - Monitoring scripts (deprecated)
- `src/script/` - Utility scripts including current-cost-forwarder.sh

## Logging
- Uses Log4j2 (`log4j2.xml` in resources)
- Default level: INFO (configurable via `--debug` flag)
- Output to console by default
