FROM eclipse-temurin:25-jdk

RUN apt-get update && apt-get install -y \
    maven \
    wget \
    && rm -rf /var/lib/apt/lists/*

RUN wget -q https://dl.google.com/linux/direct/google-chrome-stable_current_amd64.deb \
    && apt-get update \
    && apt-get install -y ./google-chrome-stable_current_amd64.deb \
    && rm google-chrome-stable_current_amd64.deb

RUN mv /opt/google/chrome/google-chrome /opt/google/chrome/google-chrome-original \
    && printf '#!/bin/sh\nexec /opt/google/chrome/google-chrome-original --headless=new --no-sandbox --disable-dev-shm-usage "$@"\n' \
    > /opt/google/chrome/google-chrome \
    && chmod +x /opt/google/chrome/google-chrome

RUN useradd -m tester

WORKDIR /app
RUN chown tester:tester /app

COPY --chown=tester:tester pom.xml .
COPY --chown=tester:tester src ./src

USER tester

RUN mvn clean package -DskipTests

CMD ["mvn", "-B", "test"]