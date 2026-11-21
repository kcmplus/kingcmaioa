FROM eclipse-temurin:21-jre-jammy AS java-runtime
WORKDIR /app
ENV TZ=Asia/Shanghai
COPY app.jar /app/app.jar
ENTRYPOINT ["java", "-Dfile.encoding=UTF-8", "-jar", "/app/app.jar"]

FROM java-runtime AS backend
COPY deploy.properties /app/deploy.properties
EXPOSE 30000

FROM java-runtime AS workflow
COPY deploy.properties /app/deploy.properties
EXPOSE 31000

FROM eclipse-temurin:21-jre-jammy AS preview
RUN apt-get update \
    && apt-get install -y --no-install-recommends libreoffice-writer libreoffice-calc libreoffice-impress fonts-noto-cjk \
    && rm -rf /var/lib/apt/lists/*
WORKDIR /opt/kkFileView
COPY config/ config/
COPY app.jar bin/kkFileView.jar
ENV KK_OFFICE_HOME=/usr/lib/libreoffice \
    KKFILEVIEW_BIN_FOLDER=/opt/kkFileView/bin
EXPOSE 30090
ENTRYPOINT ["java", "-Dfile.encoding=UTF-8", "-Dspring.config.location=file:/opt/kkFileView/config/application.properties", "-jar", "bin/kkFileView.jar"]

FROM nginx:stable-alpine AS gateway
COPY default.conf /etc/nginx/conf.d/default.conf
COPY web/ /usr/share/nginx/html/
EXPOSE 80
