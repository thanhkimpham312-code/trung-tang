#!/usr/bin/env python3
"""Fail-closed file integrity and content-type checks (not an antivirus)."""
import json
import pathlib
import sys
import zipfile

ALLOWED_EXT = {".class", ".png", ".json", ".mcmeta", ".properties", ".mf", ".txt"}
ROOTS = ("META-INF/", "assets/trungtang/", "data/", "vn/trungtang/")
TOP = {"fabric.mod.json", "trungtang.mixins.json"}
REQUIRED = {"fabric.mod.json", "vn/trungtang/TrungTangMod.class",
            "vn/trungtang/client/TrungTangClient.class"}

def validate(path):
    if path.suffix.lower() != ".jar" or not zipfile.is_zipfile(path):
        raise ValueError(f"Invalid JAR: {path}")
    with zipfile.ZipFile(path) as archive:
        if archive.testzip() is not None:
            raise ValueError("JAR CRC validation failed")
        entries = [x for x in archive.infolist() if not x.is_dir()]
        names = {x.filename for x in entries}
        if len(names) != len(entries) or not REQUIRED.issubset(names):
            raise ValueError("Duplicate entries or required mod classes missing")
        total = 0
        for info in archive.infolist():
            name = info.filename
            parts = pathlib.PurePosixPath(name).parts
            if not name or name.startswith("/") or "\\" in name or ".." in parts:
                raise ValueError(f"Unsafe path: {name}")
            if (info.external_attr >> 16) & 0o170000 == 0o120000:
                raise ValueError(f"Unexpected symbolic link: {name}")
            if info.is_dir():
                continue
            if name not in TOP and not name.startswith(ROOTS):
                raise ValueError(f"Unexpected file path: {name}")
            if pathlib.PurePosixPath(name).suffix.lower() not in ALLOWED_EXT:
                raise ValueError(f"Unknown executable/file type: {name}")
            if name.endswith(".class") and not name.startswith("vn/trungtang/"):
                raise ValueError(f"Unexpected third-party class: {name}")
            total += info.file_size
            if info.file_size > 8*1024*1024 or total > 30*1024*1024:
                raise ValueError(f"Oversized JAR content: {name}")
            data = archive.read(info)
            if name.endswith(".class") and not data.startswith(b"\\xca\\xfe\\xba\\xbe"):
                raise ValueError(f"Invalid class file: {name}")
            if name.endswith(".png") and not data.startswith(b"\\x89PNG\\r\\n\\x1a\\n"):
                raise ValueError(f"Invalid PNG: {name}")
            if name.endswith(".json"):
                json.loads(data)
        print(f"OK: {len(entries)} checked entries in {path.name}")

if __name__ == "__main__":
    if len(sys.argv) != 2:
        raise SystemExit("Usage: python3 scripts/check_mod_jar.py release/mod.jar")
    validate(pathlib.Path(sys.argv[1]))
