docker build --no-cache -f SQL\Dockerfile.PostgreSql -t smartcitypro-java/postgre-sql ../../SQL

docker build --no-cache -f Dockerfile -t smartcitypro-java/app ../../..
