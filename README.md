# BTraceIO JBang Catalog

[JBang](https://www.jbang.dev) launchers for BTraceIO tools: the [Jafar](https://github.com/btraceio/jafar)
shells, its MCP server and tools, and BTrace.

## Aliases

| Alias | Runs | Version |
|---|---|---|
| `jafar-shell` | Jafar Shell: JFR recordings, heap dumps (HPROF), pprof and OTLP profiles | latest release (`io.btrace:jafar-shell`) |
| `jafar-shell-latest` | the same, from the development snapshot | latest release + `-SNAPSHOT` |
| `jfr-shell` | the JFR-only `jfr-shell` command line (see [below](#jfr-shell-legacy)) | latest release |
| `jafar-mcp` | the Jafar MCP server, for AI agents (JFR recordings, heap dumps, pprof and OTLP profiles) | latest release (`io.btrace:jafar-mcp`; `io.btrace:jfr-mcp` up to 0.30.0) |
| `jafar-mcp-latest` | the same, from the development snapshot | latest release + `-SNAPSHOT` |
| `jfr-mcp` / `jfr-mcp-latest` | the former names of `jafar-mcp` / `jafar-mcp-latest`; they run the same thing (see [below](#mcp-server-jafar-mcp)) | the same |
| `jafar-tools-latest` | `jfr2pprof` and `scrub` | development snapshot only |
| `btrace` / `btrace-latest` | the BTrace client | `io.btrace:btrace:3.0.0-SNAPSHOT` (both) |

The `-latest` aliases (and both BTrace aliases) resolve snapshots from `https://central.sonatype.com/repository/maven-snapshots/`.
Released versions come from Maven Central and reach this catalog once Central serves them (usually
within a couple of hours of a release).

## Quick start

```bash
# Run directly; JBang resolves <alias>@btraceio from this catalog
jbang jafar-shell@btraceio recording.jfr

# Or add the catalog once and use the short alias names
jbang catalog add --name btraceio https://raw.githubusercontent.com/btraceio/jbang-catalog/main/jbang-catalog.json
```

Install a command on your `PATH`:

```bash
jbang app install --name jafar-shell jafar-shell@btraceio
jafar-shell recording.jfr
```

Jafar Shell and the Jafar MCP server need Java 25+, jafar-tools needs Java 21+; JBang downloads a matching JDK if none is installed.

## Jafar Shell (`jafar-shell`)

One shell for JFR recordings, heap dumps (`.hprof`), pprof profiles (`.pb.gz`, `.pprof`) and OTLP
profiles (`.otlp`). The prompt shows what is open (`jfr>`, `hdump>`, `pprof>`, `otlp>`).

```bash
jbang jafar-shell@btraceio recording.jfr     # interactive, with tab completion
jbang jafar-shell@btraceio heap.hprof
jbang jafar-shell@btraceio --tui             # full-screen TUI
```

```
jfr> show events/jdk.ExecutionSample | count()
jfr> show events/jdk.FileRead[bytes>1048576] | top(10, by=bytes)
jfr> open heap.hprof
hdump> help
```

One-shot commands, for scripts and CI:

```bash
jbang jafar-shell@btraceio show recording.jfr "events/jdk.ExecutionSample | count()"
jbang jafar-shell@btraceio show recording.jfr "events/jdk.FileRead | top(10, by=bytes)" --format json
jbang jafar-shell@btraceio metadata recording.jfr --events-only
jbang jafar-shell@btraceio chunks recording.jfr --summary
jbang jafar-shell@btraceio compare baseline.jfr candidate.jfr
jbang jafar-shell@btraceio script analysis.jfrs recording.jfr   # or 'script -' to read stdin
```

Arguments after the script are its `$1`, `$2`, ...; a script opens its recording itself, e.g. with
`open $1` as its first line (see [Scripting](https://github.com/btraceio/jafar/blob/main/doc/cli/Scripting.md)).

Live JVMs:

```bash
jbang jafar-shell@btraceio ps                          # local JVMs
jbang jafar-shell@btraceio tail 12345                  # stream a local JVM's events until Ctrl-C
jbang jafar-shell@btraceio tail --jmx db-host:9091     # or a remote one over JMX
```

`jafar-shell --help`, `jafar-shell compare --help` and `jafar-shell tail --help` list every option.

## jfr-shell (legacy)

`jfr-shell@btraceio` runs `jfr-shell`, the JFR-only command line, from the same released jar. Its
`open` reads JFR recordings only. Use it for what only it has, such as `script --json` (one JSON
object on stdout for the whole script):

```bash
jbang jfr-shell@btraceio script analysis.jfrs recording.jfr --json
```

For everything else, use `jafar-shell`.

## MCP server (`jafar-mcp`)

```bash
jbang jafar-mcp@btraceio --stdio            # stdio, for Claude Desktop, Claude Code and other MCP clients
jbang jafar-mcp@btraceio --stdio --attach   # stdio, relayed to one shared daemon
jbang jafar-mcp@btraceio                    # HTTP/SSE on 127.0.0.1:3000
jbang -Dmcp.port=8080 jafar-mcp@btraceio    # HTTP/SSE on another port
```

The port is a Java system property, so `-D` goes before the alias: JBang passes anything after the
alias to the server as a program argument, which it ignores.

The server was called `jfr-mcp` before. `jfr-mcp@btraceio` and `jfr-mcp-latest@btraceio` remain as
aliases of `jafar-mcp@btraceio` and `jafar-mcp-latest@btraceio`, so client configurations and
installed commands written for the old name keep working; new ones should use `jafar-mcp`.

Claude Code:

```bash
claude mcp add jafar -- jbang jafar-mcp@btraceio --stdio
```

Claude Desktop (`claude_desktop_config.json`):

```json
{
  "mcpServers": {
    "jafar": {
      "command": "jbang",
      "args": ["jafar-mcp@btraceio", "--stdio"]
    }
  }
}
```

See [doc/mcp/JBANGUsage.md](https://github.com/btraceio/jafar/blob/main/doc/mcp/JBANGUsage.md) for
the HTTP mode's token, and [doc/mcp/Daemon.md](https://github.com/btraceio/jafar/blob/main/doc/mcp/Daemon.md)
for `--attach`.

## Tools (`jafar-tools-latest`)

```bash
jbang jafar-tools-latest@btraceio jfr2pprof --config mapping.yaml --output out.pprof recording.jfr
jbang jafar-tools-latest@btraceio scrub --input recording.jfr --output scrubbed.jfr \
  --scrub-field jdk.InitialSystemProperty.value
```

Run a tool without arguments to print its usage. This alias runs the development snapshot; there is
no released-version alias yet.

## BTrace

```bash
jbang btrace@btraceio <PID> <script.java>
```

## Documentation

- [Jafar repository](https://github.com/btraceio/jafar): source, build and release notes
- [Shell usage](https://github.com/btraceio/jafar/blob/main/doc/cli/Usage.md) and
  [tutorial](https://github.com/btraceio/jafar/blob/main/doc/cli/Tutorial.md)
- [JfrPath reference](https://github.com/btraceio/jafar/blob/main/doc/cli/JFRPath.md)
- [Heap dump tutorial](https://github.com/btraceio/jafar/blob/main/doc/cli/hdump-shell-tutorial.md)
  and [pprof tutorial](https://github.com/btraceio/jafar/blob/main/doc/cli/pprof-shell-tutorial.md)
- [Scripting](https://github.com/btraceio/jafar/blob/main/doc/cli/Scripting.md)
- [JBang documentation](https://www.jbang.dev/documentation/)

## Installing JBang

```bash
curl -Ls https://sh.jbang.dev | bash -s - app setup     # macOS/Linux
iex "& { $(iwr https://ps.jbang.dev) } app setup"       # Windows (PowerShell)
brew install jbangdev/tap/jbang                         # Homebrew
sdk install jbang                                       # SDKMAN
```

## Updating

```bash
jbang app install --force --fresh --name jafar-shell jafar-shell@btraceio   # reinstall at the catalog's version
jbang --fresh jafar-shell@btraceio --version                                # re-resolve the catalog and dependencies
```

## Troubleshooting

- **A release is out but the alias runs the old version:** the catalog moves once Maven Central
  serves the release. Run with `--fresh` after that, so JBang does not use its cached catalog.
- **The catalog is not found:** add it explicitly with `jbang catalog add` (see
  [Quick start](#quick-start)), then check `jbang catalog list`.

## Contributing

Issues and pull requests go to the [Jafar repository](https://github.com/btraceio/jafar). This
catalog's Jafar entries are moved by Jafar's release workflow.

## License

Apache License 2.0; see the [Jafar repository](https://github.com/btraceio/jafar).
