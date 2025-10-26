Elevator Mod - Fabric 1.20.1 (Configured)

Summary of your choices:
- Minecraft: 1.20.1 (Fabric)
- Mod name: Elevator Mod
- Default floors when placing an elevator: 5
- Elevator speed: 1 block per second (realistic)
- Sounds: futuristic (place .ogg sound files in assets and register)
- Textures: assistant-created 16x16 futuristic placeholders

What I included in this zip:
- Full source scaffold (Java) under src/main/java
- assets (textures, sounds stub, sounds.json)
- fabric.mod.json and gradle build files configured for Fabric 1.20.1
- GitHub Actions workflow (.github/workflows/build.yml) to compile the mod automatically when pushed

How to get the .jar (two simple ways):

A) Use GitHub Actions (recommended, 1-click):
   1. Create a new GitHub repo.
   2. Upload all files from this zip into the repo root (or push via git).
   3. Ensure the default branch is 'main' and push.
   4. Go to the 'Actions' tab on GitHub; the 'Build Fabric Mod' workflow will run.
   5. When it finishes, open the workflow run and download the artifact named 'mod-jar' -> build/libs/*.jar

B) Build locally:
   1. Install Java 17.
   2. From the project root run: ./gradlew build
   3. The jar will be in build/libs/

If you want, I can:
- Provide step-by-step git commands to push to GitHub from your PC.
- Try to compile here (attempt), but this environment typically lacks Java/Gradle.

Next: do you want me to:
1) Give the exact git commands to push to a new GitHub repo (I will provide them).
2) Walk you through building on Replit/Codespaces.
3) Attempt compilation here (may fail).

