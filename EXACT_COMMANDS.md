# Exact Commands to Deploy Fixed Version

## Step 1: Navigate to Project
```powershell
cd C:\Users\LENOVO\OneDrive\FINTECH\ConfigServer
```

## Step 2: Commit All Changes
```powershell
git add .
```

## Step 3: Create Commit with Build Fixes
```powershell
git commit -m "Fix Railway build failure - downgrade Spring Cloud to 2024.0.0, add Maven optimization, improve health checks"
```

## Step 4: Push to GitHub
```powershell
git push origin main
```

## Step 5: Verify Push Successful
You should see output like:
```
To github.com:codernobert/ConfigServer.git
   aacef25..xxxxx  main -> main
```

## Step 6: Go to Railway and Redeploy

1. Open: https://railway.app/project/fc8870ec-e388-44a3-bc3c-288e1efabec7
2. Click on: **config-server-service** card
3. Click on: **"Redeploy"** button
4. Railway will auto-detect the new code and start building

## Monitoring the Build

### Expected Build Log Output (in order):
```
2026-02-19 17:54:40 [Build Started]
2026-02-19 17:54:45 scheduling build on Metal builder "builder-goucoz"
2026-02-19 17:55:10 Cloning repository...
2026-02-19 17:55:20 Detected Java 17 application
2026-02-19 17:55:30 Building with Maven...
2026-02-19 17:55:40 Downloading dependencies...
2026-02-19 17:56:00 Compiling source code...
2026-02-19 17:56:30 Packaging JAR...
2026-02-19 17:57:00 [Build Successful] ✓
2026-02-19 17:57:10 Starting application...
2026-02-19 17:57:30 Started ConfigServerApplication in X seconds
2026-02-19 17:57:40 [Running] ✓
```

### Success Indicators:
- ✅ No "Failed" status
- ✅ Service shows "Running" (green)
- ✅ No error messages in final logs
- ✅ Health check endpoint available

## Verify Deployment Success

Once "Running" appears, test in terminal:

```powershell
# Test health endpoint
curl https://<your-railway-domain>.railway.app/actuator/health

# Should return:
# {"status":"UP"}
```

## If Build Fails Again

### Option 1: Check the Error
1. Click "Build Logs" tab in Railway
2. Scroll to find the error message
3. Check BUILD_FAILURE_FIX.md for solutions

### Option 2: Force a New Build
```powershell
git commit --allow-empty -m "Trigger rebuild"
git push origin main
```

### Option 3: Clean Redeploy
1. In Railway dashboard, click ⋯ (three dots)
2. Select "Restart"
3. Or select "Clear Build Cache" then "Redeploy"

## Files Modified/Created

✅ pom.xml - Spring Cloud 2025.1.0 → 2024.0.0
✅ railway.json - Enhanced health checks
✅ Procfile - Explicit start command
✅ .mvn/maven.config - Maven optimizations
✅ BUILD_FAILURE_FIX.md - Troubleshooting guide

All files are committed and ready to go!

---

## Timeline

| Action | Time |
|--------|------|
| Commit & Push | 30 sec |
| Railway Detects Change | 1 min |
| Build Starts | 2 min |
| Build Completes | 5-8 min |
| App Starts | 2-3 min |
| **Total** | **~10-15 min** |

---

**Status:** All fixes applied and ready to deploy
**Next Action:** Run the commands above
**Expected Result:** ConfigServer running on Railway ✅


