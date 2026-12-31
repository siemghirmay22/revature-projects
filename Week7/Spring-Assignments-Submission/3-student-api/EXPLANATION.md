# How Copilot Used SPEC.md and AGENTS.md

Copilot used SPEC.md to know what to build and AGENTS.md to know how to build it. SPEC.md gave it the student fields, endpoints, seven business rules and status codes. AGENTS.md told it to use a controller, service and repository, constructor injection and an in-memory ArrayList, with no database.

I first asked for a 10-bullet summary to check that it understood both files. It then created the four classes, and I used a new chat to generate the tests, so the expected results came from SPEC.md and not from the code.

At first Copilot was in Ask mode and could not create files, so I switched to Agent mode. It also could not run Maven from the terminal, so I ran the tests in Eclipse.

All 10 tests passed, so there were no failures to analyze. A review of the tests showed that a completely missing name was not covered, so that case was added and the tests were run again. All 10 still passed.
