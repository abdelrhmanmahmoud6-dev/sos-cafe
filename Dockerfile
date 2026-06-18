# استخدام نسخة جافا 25 المتوافقة مع جهازك لبناء المشروع
FROM openjdk:25-slim
WORKDIR /app
# نسخ ملف الـ JAR اللي طلع من خطوة الـ package
COPY target/*.jar app.jar
# تشغيل المشروع
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]