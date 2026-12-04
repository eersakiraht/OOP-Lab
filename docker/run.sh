#!/bin/bash
# Tharika sree R - 2117250020477
# Runs one experiment:   docker compose run --rm lab <number>

LAB=${LAB:-/lab}
C=$LAB/classes
FX="--module-path /usr/share/openjfx/lib --add-modules javafx.controls,javafx.media"

menu() {
    echo "=============================================="
    echo "  OOP Lab - Tharika sree R - 2117250020477"
    echo "=============================================="
    echo "  1  Sum of numbers from 1 to N"
    echo "  2  Prime number check"
    echo "  3  Fibonacci using recursion"
    echo "  4  Classes and objects (Car)"
    echo "  5  Inheritance (Shape, Circle, Rectangle)"
    echo "  6  Banking system using interfaces"
    echo "  7  Exception handling (divide by zero)"
    echo "  8  Multithreaded race"
    echo "  9  Generic binary tree (DFS and BFS)"
    echo " 10  Client server using sockets"
    echo " 11  MySQL database using JDBC"
    echo " 12  Multithreaded server using RMI"
    echo " 13  Temperature converter (Swing GUI)"
    echo " 14  Music player (JavaFX GUI)"
    echo " 15  Real-time data visualization (JavaFX GUI)"
    echo "=============================================="
}

# Starts a virtual screen that is shown in the browser, with sound
start_gui() {
    export DISPLAY=:1
    Xvfb :1 -screen 0 1280x800x24 >/dev/null 2>&1 &
    sleep 1
    fluxbox >/dev/null 2>&1 &
    x11vnc -display :1 -forever -shared -nopw -quiet -rfbport 5900 >/dev/null 2>&1 &
    websockify --web "$LAB/web" 6080 localhost:5900 >/dev/null 2>&1 &

    pulseaudio --start --exit-idle-time=-1 >/dev/null 2>&1
    (while true; do
        ffmpeg -loglevel quiet -f pulse -i @DEFAULT_MONITOR@ -ac 2 -ar 44100 \
               -c:a libmp3lame -b:a 160k -f mp3 -listen 1 http://0.0.0.0:6081/stream.mp3
        sleep 0.2
     done) &
    sleep 2

    echo
    echo "=================================================================="
    echo "  The window is open. On your computer, open this in a browser:"
    echo
    echo "      http://localhost:6080"
    echo
    echo "  Click 'Turn on sound' on that page to hear audio."
    echo "  Close the program window (or press Ctrl+C here) to finish."
    echo "=================================================================="
    echo
}

n=$1
if [ -z "$n" ]; then
    menu
    read -p "Enter experiment number (1-15): " n
fi

case $n in
    1)  java -cp "$C/Exp1_SumOfNumbers" programs.Demo ;;
    2)  java -cp "$C/Exp2_PrimeCheck" programs.Demo ;;
    3)  echo "Enter n:"; java -cp "$C/Exp3_FibonacciRecursion" com.tharika.Demo ;;
    4)  java -cp "$C/Exp4_ClassesAndObjects" com.tharika.CarDemo ;;
    5)  java -cp "$C/Exp5_Inheritance" com.tharika.Demo ;;
    6)  java -cp "$C/Exp6_InterfaceBanking" programs.Task11 ;;
    7)  java -cp "$C/Exp7_ExceptionHandling" programs.Task11 ;;
    8)  java -cp "$C/Exp8_MultithreadedRace" programs.Task11 ;;
    9)  java -cp "$C/Exp9_GenericBinaryTree" programs.Task11 ;;
    10)
        CP="$C/Exp10_SocketProgramming"
        echo "----- Starting Server -----"
        java -cp "$CP" programs.Server &
        sleep 2
        echo; echo "----- Client 1 -----"
        java -cp "$CP" programs.Client
        sleep 1
        echo; echo "----- Client 2 -----"
        java -cp "$CP" programs.Client
        wait
        ;;
    11)
        java -cp "$C/Exp11_JDBC:$LAB/lib/*" Task1 ;;
    12)
        CP="$C/Exp12_RMI"
        echo "----- Starting RMI Server -----"
        java -cp "$CP" Server &
        SERVER=$!
        sleep 3
        echo; echo "----- Client -----"
        echo "(Example input: 2, then  C1 2000  and  C2 1000)"
        java -cp "$CP" Client
        sleep 1
        kill $SERVER 2>/dev/null
        ;;
    13)
        start_gui
        java -cp "$C/Exp13_TemperatureConverter" Task1 ;;
    14)
        start_gui
        cd "$LAB/player" && java $FX -cp "$C/Exp14_MediaPlayer" programs.Task10 ;;
    15)
        start_gui
        java $FX -cp "$C/Exp15_RealTimeDataVisualization" Task1 ;;
    *)
        echo "Please enter a number from 1 to 15." ; exit 1 ;;
esac
