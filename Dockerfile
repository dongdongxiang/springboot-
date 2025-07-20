# Use an official OpenJDK runtime as a base image
FROM openjdk:8-jre-slim

# 安装中文字体和必要的库
RUN apt-get update && \
    apt-get install -y --no-install-recommends \
        fonts-wqy-microhei \
        fonts-wqy-zenhei \
        ttf-mscorefonts-installer \
        fontconfig && \
    apt-get clean && \
    rm -rf /var/lib/apt/lists/*

# 验证字体安装
RUN fc-list :lang=zh

# Set working directory inside container
WORKDIR /app

# Add timezone data package
RUN apk add --no-cache tzdata

# Set timezone
ENV TZ=Asia/Shanghai

# Copy the jar file into the container
COPY /ruoyi-admin/target/ruoyi-admin.jar /app/
COPY ry.sh /app/

# Make the script executable
RUN chmod +x /app/ry.sh

# Create logs directory
RUN mkdir -p /app/logs

# Expose the port the application runs on
EXPOSE 8080

# Set environment variables if needed
# ENV SPRING_PROFILES_ACTIVE=prod

# Command to run the application
CMD ["sh", "-c", "/app/ry.sh start && tail -f /app/logs/ruoyi-admin.jar.log"]
