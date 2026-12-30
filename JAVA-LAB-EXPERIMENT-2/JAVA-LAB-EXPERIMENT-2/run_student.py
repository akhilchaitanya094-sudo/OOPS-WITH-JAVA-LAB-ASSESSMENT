import subprocess

for cmd in (["javac", "Student.java"], ["java", "Student"]):
    print("$", " ".join(cmd))
    result = subprocess.run(cmd, capture_output=True, text=True)
    print(result.stdout, result.stderr, sep="", end="")
    if result.returncode != 0:
        break
