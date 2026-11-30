<div align="center">

<h1>ClientHub</h1>

<p><strong>A client management CRUD built with core Java.</strong><br/>
My first Java project, created to build and document my growth as a back-end developer.</p>

<img src="https://img.shields.io/badge/Java-18181f?style=for-the-badge&logo=openjdk&logoColor=fb7185" alt="Java"/>
<img src="https://img.shields.io/badge/Console_App-18181f?style=for-the-badge&logo=windows-terminal&logoColor=white" alt="Console application"/>
<img src="https://img.shields.io/badge/CRUD-9f1239?style=for-the-badge&logo=java&logoColor=white" alt="CRUD"/>

</div>

<br/>

<h2 align="center">01 — About the project</h2>

<p align="center">
ClientHub is a terminal application for practicing Java fundamentals through a simple client registry.
It uses objects and an in-memory list, with no frameworks or database.
</p>

<br/>

<h2 align="center">02 — Features</h2>

- Create clients with a name, email, phone number, and address
- Generate a UUID for each client
- View a client's details by ID
- Update a client's details by ID
- Remove a client by ID

<br/>

<h2 align="center">03 — Code structure</h2>

| Class | Responsibility |
| --- | --- |
| <code>Main</code> | Displays the menu, collects input, and calls the services |
| <code>ClientServices</code> | Stores the client list and performs CRUD operations |
| <code>ClientsData</code> | Represents a client and stores its ID and details |

<br/>

<h2 align="center">04 — Technologies and concepts</h2>

<p align="center">
<img src="https://skillicons.dev/icons?i=java,git,github,vscode&theme=dark&perline=4" alt="Java, Git, GitHub, and Visual Studio Code"/>
</p>

<p align="center">
<sub>Core Java · Object-oriented programming · ArrayList · UUID · Scanner</sub>
</p>

<br/>

<h2 align="center">05 — How to run</h2>

<p>JDK 8 or later is required. Run the commands from the repository root.</p>

### Windows PowerShell

~~~powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out Application/src/Main.java Application/src/assets/ClientsData.java Application/src/assets/ClientServices.java
java -cp out Main
~~~

### Linux or macOS

~~~bash
mkdir -p out
javac -d out Application/src/Main.java Application/src/assets/ClientsData.java Application/src/assets/ClientServices.java
java -cp out Main
~~~

When you create a client, copy the displayed UUID. Use it to view, update, or remove that record.

<br/>

<h2 align="center">06 — Data storage and next steps</h2>

<p>
Client records are stored in an in-memory <code>ArrayList</code> and exist only while the application is running.
They are lost when the program exits. File or database persistence can be added in a future step as I continue
learning Java.
</p>

<p align="center">
<a href="https://github.com/devcleiber">GitHub — Cleiber Dorneles</a>
</p>