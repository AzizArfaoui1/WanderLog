FROM eclipse-temurin:21-jre-noble

WORKDIR /app

# Update Ubuntu packages to receive security fixes
RUN apt-get update \
    && apt-get upgrade -y \
    && rm -rf /var/lib/apt/lists/*

RUN useradd --system --uid 10001 app

COPY target/*.jar app.jar

USER 10001

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]