#!/usr/bin/env bash
# Skrip Penghubung AI CLI (Gemini & Codex) di Termux
# Digunakan untuk mengarahkan prompt ke CLI yang sesuai.

COMMAND=\$1
shift

if [ "\$COMMAND" == "gemini" ]; then
  echo "[AI Bridge] Memanggil Gemini CLI..."
  gemini "\$@"
elif [ "\$COMMAND" == "codex" ]; then
  echo "[AI Bridge] Memanggil Codex CLI..."
  codex "\$@"
else
  echo "Gunakan: ./bridge-ai.sh [gemini|codex] [pesan/argumen]"
  exit 1
fi
