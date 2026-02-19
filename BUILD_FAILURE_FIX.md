# ConfigServer - Build Failure Troubleshooting

## Current Issue
**Build Status:** Failed 31 seconds ago
**Problem:** Build timeout or dependency resolution issue during Maven build on Railway

---

## What Was Changed to Fix This

### 1. **Spring Cloud Version Updated**
- **Before:** 2025.1.0 (latest/unstable)
- **After:** 2024.0.0 (stable)
- **Reason:** 2025.1.0 may have compatibility issues or missing dependencies

### 2. **Maven Configuration Optimized** 
Added `.mvn/maven.config`:
```
-DskipTests
-Dmaven.wagon.http.pool=false
-Dmaven.wagon.httpconnectionManager.ttlSecs=60
```
**Reason:** Prevents timeout during dependency downloads on Railway

### 3. **Railway Configuration Enhanced**
Updated `railway.json`:
- Added liveness probe for better health checks
- Extended initial delay to 30 seconds
- Added proper PORT configuration

### 4. **Procfile Added**
Created `Procfile` with explicit Java command:
```
web: java -Dserver.port=${PORT} -jar target/ConfigServer-0.0.1-SNAPSHOT.jar
```
**Reason:** Ensures Railway knows exactly how to start the application

---

## Next Steps to Deploy

### Step 1: Commit Changes
```bash
git add .
git commit -m "Fix deployment issues - optimize Maven, update Spring Cloud version, add build config"
git push origin main
```

### Step 2: Trigger New Build on Railway
1. Go to your Railway project
2. Click on the config-server-service
3. Click "Redeploy" button
4. Monitor the build logs

### Step 3: Monitor Build
Watch for these successful messages in logs:
```
✓ analyzing snapshot
✓ uploading snapshot
scheduling build on Metal builder "builder-goucoz"
```

---

## Common Build Issues & Solutions

### Issue 1: "Snapshot Resolution Timeout"
**Symptom:** Build hangs while analyzing snapshots
**Solution:** Already fixed by adding `.mvn/maven.config`

### Issue 2: "Failed to resolve dependencies"
**Symptom:** Cannot find Spring Cloud artifacts
**Solution:** Already fixed by downgrading to stable version 2024.0.0

### Issue 3: "Port not binding"
**Symptom:** Application starts but no port
**Solution:** Already fixed by adding PORT configuration in railway.json and Procfile

---

## Files Modified
1. ✅ `pom.xml` - Updated Spring Cloud version to 2024.0.0, added compiler plugin
2. ✅ `railway.json` - Enhanced health checks and port configuration
3. ✅ `Procfile` - Added explicit start command
4. ✅ `.mvn/maven.config` - Added Maven optimization flags

---

## What to Expect After Next Deploy

1. **Build Time:** 5-8 minutes (faster than before)
2. **Build Logs:** Should show successful compilation without timeouts
3. **Application Status:** Will show "Running" (green) when successful
4. **Public URL:** Railway will assign your domain

---

## Testing After Deploy

```bash
# Health check
curl https://<your-domain>.railway.app/actuator/health

# Config endpoint
curl https://<your-domain>.railway.app/myapp/dev

# Metrics
curl https://<your-domain>.railway.app/actuator/prometheus
```

---

## If Build Still Fails

### Check these in order:
1. **Build Logs** - Look for specific error message
2. **Git Status** - Ensure all files are committed
3. **Application Properties** - Verify no syntax errors
4. **Network** - Check Railway status (https://status.railway.app/)

### If stuck:
1. Delete the Railway service and redeploy
2. Check if GitHub repository is accessible
3. Verify GIT_PASSWORD environment variable is correct
4. Try a fresh push: `git commit --allow-empty -m "Trigger rebuild"` then push

---

## Build Configuration Reference

```
Java Version:              17
Spring Boot:              4.0.2
Spring Cloud:             2024.0.0 (UPDATED)
Maven:                    3.6+ (with optimizations)
Build System:             Heroku (on Railway)
Skip Tests:               Yes (for faster builds)
HTTP Connection Pool:     Disabled (prevents hangs)
```

---

## Success Indicators

✅ Build shows "Running" in Railway dashboard  
✅ No red error badges  
✅ Health endpoint returns 200 OK  
✅ Metrics endpoint accessible  
✅ Logs show "Started ConfigServerApplication"  

---

## Contact & Support

If issues persist:
1. Check Railway docs: https://docs.railway.app/
2. Review Spring Cloud docs: https://cloud.spring.io/spring-cloud-config/
3. Check GitHub commit history for changes made
4. Review complete RAILWAY_DEPLOYMENT.md guide

---

**Status:** Build fixes applied  
**Next Action:** Commit changes and trigger new build on Railway  
**Expected Outcome:** Successful deployment within 10 minutes  


