FROM gradle:8.10.1
WORKDIR /opt/app
COPY ./build/libs/S3-IA-InventoryManagement-0.0.1-SNAPSHOT.jar ./

ENTRYPOINT ["sh", "-c", "java ${JAVA_OPTS} -jar S3-IA-InventoryManagement-0.0.1-SNAPSHOT.jar"]