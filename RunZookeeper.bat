@echo off
REM Change directory to the Kafka installation path
cd /d N:/Ph.D/Phd_MSA_app/REST_OrderDeliverySys-master_kafka_micro_5/kafka_2.12-2.5.0

REM Start Git Bash and execute the Zookeeper script
"C:\Program Files\Git\bin\bash.exe" -c "bin/zookeeper-server-start.sh config/zookeeper.properties"
