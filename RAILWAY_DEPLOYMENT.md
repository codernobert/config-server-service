# Railway Deployment Guide for ConfigServer

## Overview
This guide explains how to deploy the Spring Cloud Config Server to Railway.io.

## Prerequisites
- Railway.io account (https://railway.app)
- GitHub repository with your config files (https://github.com/codernobert/config-repo.git)
- Git PAT (Personal Access Token) for private GitHub access (if needed)

## Steps to Deploy on Railway

### 1. Push Code to GitHub
```bash
git add .
git commit -m "Prepare for Railway deployment"
git push origin main
```

### 2. Connect to Railway

1. Go to [Railway.io](https://railway.app)
2. Sign in with GitHub
3. Click **New Project** → **Deploy from GitHub repo**
4. Select your ConfigServer repository
5. Railway will automatically detect it's a Maven/Spring Boot project

### 3. Configure Environment Variables

In Railway dashboard, add these environment variables:

#### Required Variables:
```
PORT=8888
```

#### Optional (for GitHub authentication):
If your config repo is private, add:
```
GIT_USERNAME=<your-github-username>
GIT_PASSWORD=<your-github-personal-access-token>
```

**To create a GitHub PAT:**
1. Go to GitHub Settings → Developer settings → Personal access tokens
2. Click "Generate new token (classic)"
3. Select `repo` scope (full control of private repositories)
4. Copy the token and paste in Railway's `GIT_PASSWORD` field

### 4. Configure Railway Settings

In the Railway dashboard:

**Networking:**
- Enable "Public Domain" - Railway will provide a unique domain

**Build:**
- Builder: Heroku (automatic)
- Start command: `java -jar target/ConfigServer-0.0.1-SNAPSHOT.jar`

**Health Check (Optional but Recommended):**
- Endpoint: `/actuator/health`
- Interval: 10s
- Timeout: 5s

### 5. Deploy

1. Click **Deploy** - Railway will:
   - Detect Java 17 requirement
   - Run `mvn clean package`
   - Build and start the application
   - Assign a public domain

2. Monitor logs in Railway dashboard
3. Once deployed, your Config Server will be accessible at:
   ```
   https://<railway-domain>.railway.app
   ```

## Testing the Deployment

### Check Server Health
```bash
curl https://<railway-domain>.railway.app/actuator/health
```

### Fetch Configuration
```bash
curl https://<railway-domain>.railway.app/<app-name>/<profile>
```

Example:
```bash
curl https://<railway-domain>.railway.app/microservice/production
```

### Check Prometheus Metrics
```bash
curl https://<railway-domain>.railway.app/actuator/prometheus
```

## Troubleshooting

### Error: "Circular placeholder reference 'GIT_PASSWORD'"
**Solution:** This has been fixed in `application.properties`. The password now has an empty default value (`${GIT_PASSWORD:}`), allowing the app to start even without the variable set.

### Error: "Failed to connect to Git repository"
**Causes & Solutions:**
1. **Wrong URL**: Verify the Git URI is correct
   ```
   spring.cloud.config.server.git.uri=https://github.com/codernobert/config-repo.git
   ```

2. **Private repo without credentials**: Add `GIT_USERNAME` and `GIT_PASSWORD` in Railway

3. **Invalid token**: Ensure GitHub PAT has `repo` scope

### Error: "Port 8888 already in use"
**Solution:** Railway automatically assigns ports. The `server.port=8888` setting in `application.properties` is for local development. Railway overrides this with its own port via the `PORT` environment variable.

### Application takes too long to start
**Solution:** Git cloning on startup can be slow. Monitor logs:
```
spring.cloud.config.server.git.clone-on-start=true
spring.cloud.config.server.git.refreshRate=1
```

For large repos, consider increasing the timeout or using `clone-on-start=false` with manual refresh.

## Application Properties Reference

| Property | Default | Purpose |
|----------|---------|---------|
| `spring.application.name` | ConfigServer | Application identifier |
| `server.port` | 8888 | Local port (Railway overrides with PORT env var) |
| `spring.cloud.config.server.git.uri` | - | Git repository URL |
| `spring.cloud.config.server.git.username` | oauth2 | GitHub username for authentication |
| `spring.cloud.config.server.git.password` | (empty) | GitHub PAT or password |
| `spring.cloud.config.server.git.clone-on-start` | true | Clone repo on application startup |
| `spring.cloud.config.server.git.refreshRate` | 1 | Refresh interval in seconds |
| `management.endpoints.web.exposure.include` | prometheus | Exposed actuator endpoints |

## File Structure
```
ConfigServer/
├── src/
│   ├── main/
│   │   ├── java/com/config/configserver/
│   │   │   └── ConfigServerApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── Dockerfile (optional, Railway uses Maven)
├── pom.xml
└── RAILWAY_DEPLOYMENT.md (this file)
```

## Advanced Configuration

### Using a Dockerfile (Optional)
If you prefer Docker deployment over Maven:

Create `Dockerfile`:
```dockerfile
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/target/ConfigServer-0.0.1-SNAPSHOT.jar .
EXPOSE 8888
CMD ["java", "-jar", "ConfigServer-0.0.1-SNAPSHOT.jar"]
```

Railway will detect and use this automatically.

### Scaling on Railway
- **Memory**: Default is usually sufficient, but can be increased in Railway settings
- **Replicas**: Not needed for a config server (stateless single instance)
- **Auto-deploy**: Enable "Auto-deploy on push" for CI/CD

## Monitoring

### View Logs
1. Railway Dashboard → Your Project → Logs tab
2. Filter by service name or search for errors

### Metrics
Access Prometheus metrics for monitoring:
```
https://<railway-domain>.railway.app/actuator/prometheus
```

## Next Steps

1. **Configure Clients**: Update your microservices to point to:
   ```
   spring.config.import=configserver:https://<railway-domain>.railway.app
   ```

2. **Set Up CI/CD**: Railway auto-deploys on push. Configure branch protection if needed.

3. **Monitor**: Set up alerts for application health in Railway dashboard.

4. **Backup**: Regularly commit configuration changes to your config-repo.

## Support & Documentation

- [Railway Documentation](https://docs.railway.app/)
- [Spring Cloud Config Server](https://cloud.spring.io/spring-cloud-config/reference/html/)
- [Railway Java Deployment](https://docs.railway.app/deployment-methods/dockerfile)

---

**Last Updated:** February 2026
**Java Version:** 17
**Spring Boot Version:** 4.0.2
**Spring Cloud Version:** 2025.1.0

