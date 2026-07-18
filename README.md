This is an ai agent that will analyse changes to a project and take in an sop setting to determine if the changes follow the given sop and if it doesnt it should inform the user where it fails.
To run it do
    mvn clean compile
    mvn exec:java Dexec.mainClass="com.julianrschutz.Agent.App" -Dexec.args="<repository path>"