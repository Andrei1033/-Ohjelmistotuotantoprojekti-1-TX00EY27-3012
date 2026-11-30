$configPath = (Resolve-Path .\src\main\resources\database.properties).Path

docker run --rm `
  -e DISPLAY=host.docker.internal:0.0 `
  -e DATABASE_CONFIG_FILE=/app/config/database.properties `
  --mount "type=bind,source=$configPath,target=/app/config/database.properties,readonly" `
  aarohaavisto/classroom_attendance_system:latest