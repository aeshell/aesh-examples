package org.acme.quickstart;

import org.aesh.AeshConsoleRunner;
import org.aesh.command.Command;
import org.aesh.command.CommandDefinition;
import org.aesh.command.CommandResult;
import org.aesh.command.invocation.CommandInvocation;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SimpleExample {

    public static void main(String[] args) {
        AeshConsoleRunner.builder()
                .command(HelloCommand.class)
                .prompt("[simple@aesh]$ ")
                .addExitCommand()
                .start();
    }

    @CommandDefinition(name = "hello", description = "hello from aesh")
    public static class HelloCommand implements Command {
        @Override
        public CommandResult execute(CommandInvocation ci) {
            // ci.print(ANSI.ALTERNATE_BUFFER);
            ci.getShell().enableAlternateBuffer();
            ci.println("Hello from Aesh!");
            try {
                Thread.sleep(3000);
            }
            catch(Exception e) {

            }
            // ci.print(ANSI.MAIN_BUFFER);
            ci.getShell().enableMainBuffer();
            return CommandResult.SUCCESS;
        }
    }
}
