@echo off
REM Navigate to Kafka directory
cd /d N:/Ph.D/Phd_MSA_app/REST_OrderDeliverySys-master_kafka_micro_5/kafka_2.12-2.5.0

REM Start Kafka server using Git Bash
"C:\Program Files\Git\bin\bash.exe" -c "bin/kafka-server-start.sh config/server.properties"

REM Pause to keep the window open
echo.
echo Press any key to exit...
pause
