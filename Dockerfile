FROM eclipse-temurin:21-jre-alpine 
WORKDIR /app 

# Create non-root user for container security 
RUN addgroup -S appgroup && adduser -S appuser -G appgroup 
COPY target/shopping-cart-*.jar app.jar 
RUN chown appuser:appgroup /app/app.jar 
USER appuser 
EXPOSE 8080 
ENTRYPOINT ["java", "-jar", "/app/app.jar"]