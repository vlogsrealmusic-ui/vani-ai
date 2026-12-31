import json, time
from pathlib import Path

LOG_FILE = Path.home() / "vani-ai/logs/audit.jsonl"

def audit(action, granted, detail):
    LOG_FILE.parent.mkdir(parents=True, exist_ok=True)
    entry = {"ts": int(time.time()), "action": action, "granted": granted, "detail": detail}
    with LOG_FILE.open("a", encoding="utf-8") as f:
        f.write(json.dumps(entry, ensure_ascii=False) + "\n")
    return entry

def handle_voice_command(command: str, permissions: dict, speaker_match: bool):
    cmd = command.strip().lower()
    if not speaker_match:
        return audit("voice_gate", False, "Speaker mismatch - ignored")
    if "light on" in cmd or "rgb on" in cmd:
        if not permissions.get("overlay", False):
            return audit("rgb_on", False, "Missing OVERLAY permission")
        return audit("rgb_on", True, "Soft blue & pink overlay ON")
    if "light off" in cmd or "rgb off" in cmd:
        return audit("rgb_off", True, "RGB overlay OFF")
    return audit("unknown", False, command)

def intruder_alert_text(gmail_name: str) -> str:
    safe_name = (gmail_name or "").strip() or "User"
    return f"{safe_name}, आपका फ़ोन किसी और ने छुआ है, मैंने फ़ोटो खींच ली है।"

if __name__ == "__main__":
    print(handle_voice_command("rgb on", {"overlay": True}, True))
    print(intruder_alert_text("Akshay"))
