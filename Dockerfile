# OOP Lab - Tharika sree R - 2117250020477
# Java 21 + JavaFX + a browser-based screen (noVNC) with sound for the GUI experiments

FROM ubuntu:24.04

ENV DEBIAN_FRONTEND=noninteractive \
    LANG=C.UTF-8

RUN apt-get update && apt-get install -y --no-install-recommends \
        openjdk-21-jdk \
        openjfx libopenjfx-jni libavcodec60 \
        xvfb x11vnc fluxbox novnc python3-websockify \
        pulseaudio libasound2-plugins ffmpeg \
        fonts-dejavu-core curl ca-certificates \
    && rm -rf /var/lib/apt/lists/*

# Send JavaFX / Java sound to PulseAudio (it is streamed to the browser)
RUN printf 'pcm.!default { type pulse }\nctl.!default { type pulse }\n' > /etc/asound.conf

# MySQL JDBC driver for Exp 11
RUN mkdir -p /lab/lib && curl -fsSL -o /lab/lib/mysql-connector-j-9.1.0.jar \
        https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/9.1.0/mysql-connector-j-9.1.0.jar

COPY . /lab
WORKDIR /lab

# Fix Windows line endings if the repo was cloned on Windows, then compile everything
RUN sed -i 's/\r$//' docker/*.sh \
    && chmod +x docker/*.sh \
    && docker/build.sh \
    && mkdir -p /lab/web && cp -r /usr/share/novnc/. /lab/web/ && cp docker/index.html /lab/web/index.html

RUN useradd -m student && chown -R student /lab
USER student

ENTRYPOINT ["/lab/docker/run.sh"]
