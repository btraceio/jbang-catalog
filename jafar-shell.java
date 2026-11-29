///usr/bin/env jbang "$0" "$@" ; exit $?
//JAVA 26+
//DEPS io.btrace:jafar-shell:0.30.0
//DEPS org.slf4j:slf4j-simple:2.0.5
//REPOS mavenCentral

//DESCRIPTION Interactive CLI for exploring and analyzing JFR files
//MAIN io.jafar.shell.Main

/*
 * jfr-shell - JBang Launcher Script (the jfr-shell@btraceio alias)
 *
 * Runs jfr-shell (io.jafar.shell.Main), the JFR-only command line, from the released
 * io.btrace:jafar-shell jar. The jafar-shell@btraceio alias runs the same jar's own Main-Class,
 * the Jafar Shell, which also opens heap dumps and pprof/OTLP profiles.
 *
 * Usage:
 *   jbang jafar-shell.java [options] [file.jfr]
 *   jbang jfr-shell@btraceio [options] [file.jfr]
 *
 * For more information: https://github.com/btraceio/jafar
 */
