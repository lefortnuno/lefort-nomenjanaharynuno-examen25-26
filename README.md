# lefort-nomenjanaharynuno-examen25-26



cd ms-discovery
mvn clean install -DskipTests

cd ../config-service
mvn clean install -DskipTests

cd ../ms-gateway
mvn clean install -DskipTests

cd ../cours-service
mvn clean install -DskipTests

cd ../student-service
mvn clean install -DskipTests

cd ../participation-service
mvn clean install -DskipTests

cd ..

docker compose down -v
docker compose build --no-cache
docker compose up -d
 