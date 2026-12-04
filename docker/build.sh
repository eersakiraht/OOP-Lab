#!/bin/bash
# Compiles every experiment into /lab/classes/<experiment folder>
set -e
LAB=${LAB:-/lab}
FX="--module-path /usr/share/openjfx/lib --add-modules javafx.controls,javafx.media"
CP="$LAB/lib/*"

cd "$LAB"
for d in Exp*/; do
    d=${d%/}
    out=$LAB/classes/$d
    mkdir -p "$out"
    opts=""
    case $d in Exp14_*|Exp15_*) opts=$FX ;; esac
    echo "Compiling $d"
    javac -nowarn -cp "$CP" $opts -d "$out" $(find "$d/src" -name '*.java')
    # copy resources such as player.css next to the classes
    (cd "$d/src" && find . -type f ! -name '*.java' -exec cp --parents {} "$out" \;)
done

# Ubuntu's JavaFX cannot decode MP3, so the Docker copy of the songs is converted to WAV
mkdir -p "$LAB/player/songs"
for f in "$LAB"/Exp14_MediaPlayer/songs/*.mp3; do
    name=$(basename "$f" .mp3)
    ffmpeg -loglevel error -y -i "$f" -ar 44100 -ac 2 "$LAB/player/songs/$name.wav"
done
