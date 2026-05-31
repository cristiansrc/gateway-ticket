# Graph Report - gateway-ticket  (2026-05-31)

## Corpus Check
- 13 files · ~10,072 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 96 nodes · 86 edges · 15 communities (11 shown, 4 thin omitted)
- Extraction: 100% EXTRACTED · 0% INFERRED · 0% AMBIGUOUS
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `dacdfb9b`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- [[_COMMUNITY_Community 0|Community 0]]
- [[_COMMUNITY_Community 1|Community 1]]
- [[_COMMUNITY_Community 2|Community 2]]
- [[_COMMUNITY_Community 3|Community 3]]
- [[_COMMUNITY_Community 4|Community 4]]
- [[_COMMUNITY_Community 5|Community 5]]
- [[_COMMUNITY_Community 6|Community 6]]
- [[_COMMUNITY_Community 7|Community 7]]
- [[_COMMUNITY_Community 8|Community 8]]
- [[_COMMUNITY_Community 9|Community 9]]
- [[_COMMUNITY_Community 10|Community 10]]
- [[_COMMUNITY_Community 11|Community 11]]

## God Nodes (most connected - your core abstractions)
1. `What You Must Do When Invoked` - 16 edges
2. `/graphify` - 15 edges
3. `Editing this README` - 14 edges
4. `gateway-ticket` - 6 edges
5. `SecurityConfig` - 4 edges
6. `Step 3 - Extract entities and relationships` - 4 edges
7. `main()` - 3 edges
8. `RouteConfig` - 3 edges
9. `For /graphify query` - 3 edges
10. `CorsConfigurationSource` - 2 edges

## Surprising Connections (you probably didn't know these)
- None detected - all connections are within the same source files.

## Import Cycles
- None detected.

## Communities (15 total, 4 thin omitted)

### Community 0 - "Community 0"
Cohesion: 0.12
Nodes (16): For --cluster-only, For git commit hook, For /graphify add, For /graphify explain, For /graphify path, For /graphify query, For native CLAUDE.md integration, For --update (incremental re-extraction) (+8 more)

### Community 1 - "Community 1"
Cohesion: 0.13
Nodes (15): Step 0 - Clone GitHub repo(s) (only if a GitHub URL was given), Step 1 - Ensure graphify is installed, Step 2.5 - Transcribe video / audio files (only if video files detected), Step 2 - Detect files, Step 4 - Build graph, cluster, analyze, generate outputs, Step 5 - Label communities, Step 6 - Generate Obsidian vault (opt-in) + HTML, Step 6b - Wiki (only if --wiki flag) (+7 more)

### Community 2 - "Community 2"
Cohesion: 0.15
Nodes (11): AbstractAuthenticationToken, Boolean, SecurityConfig, CorsConfigurationSource, Jwt, List, Long, Mono (+3 more)

### Community 3 - "Community 3"
Cohesion: 0.14
Nodes (14): Authors and acknowledgment, Badges, Contributing, Description, Editing this README, Installation, License, Name (+6 more)

### Community 4 - "Community 4"
Cohesion: 0.29
Nodes (6): Add your files, Collaborate with your team, gateway-ticket, Getting started, Integrate with your tools, Test and Deploy

### Community 5 - "Community 5"
Cohesion: 0.33
Nodes (4): RouteConfig, RouteLocator, RouteLocatorBuilder, String

### Community 6 - "Community 6"
Cohesion: 0.40
Nodes (4): Array, String, main(), TicketApplication

### Community 7 - "Community 7"
Cohesion: 0.50
Nodes (4): Part A - Structural extraction for code files, Part B - Semantic extraction (parallel subagents), Part C - Merge AST + semantic into final extraction, Step 3 - Extract entities and relationships

## Knowledge Gaps
- **67 isolated node(s):** `TicketApplication`, `Array`, `String`, `String`, `RouteLocatorBuilder` (+62 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **4 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `What You Must Do When Invoked` connect `Community 1` to `Community 0`, `Community 7`?**
  _High betweenness centrality (0.101) - this node is a cross-community bridge._
- **Why does `/graphify` connect `Community 0` to `Community 1`?**
  _High betweenness centrality (0.094) - this node is a cross-community bridge._
- **Why does `Editing this README` connect `Community 3` to `Community 4`?**
  _High betweenness centrality (0.038) - this node is a cross-community bridge._
- **What connects `TicketApplication`, `Array`, `String` to the rest of the system?**
  _67 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Community 0` be split into smaller, more focused modules?**
  _Cohesion score 0.11764705882352941 - nodes in this community are weakly interconnected._
- **Should `Community 1` be split into smaller, more focused modules?**
  _Cohesion score 0.13333333333333333 - nodes in this community are weakly interconnected._
- **Should `Community 3` be split into smaller, more focused modules?**
  _Cohesion score 0.14285714285714285 - nodes in this community are weakly interconnected._