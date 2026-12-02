///usr/bin/env jbang "$0" "$@" ; exit $?
//JAVA 26+
//DEPS io.btrace:jafar-mcp:0.31.0-SNAPSHOT
//REPOS mavenCentral,https://central.sonatype.com/repository/maven-snapshots/

//DESCRIPTION Jafar MCP server, latest development snapshot
//MAIN io.jafar.mcp.JafarMcpServer

/*
 * Jafar MCP server (latest/snapshot) - JBang Launcher Script
 *
 * Usage:
 *   jbang jafar-mcp-latest@btraceio [options]
 *
 * The jafar-mcp-latest alias and jfr-mcp-latest, the server's former name, both run this file.
 * The //DEPS line names io.btrace:jfr-mcp until the first io.btrace:jafar-mcp release; jafar's
 * release automation (scripts/jbang-catalog.sh) rewrites the artifactId with the version then.
 *
 * For more information: https://github.com/btraceio/jafar
 */
