### Quality Policy
> Describe your Quality Policy in detail for your project (remember what I ask you to do when I talk about the "In your Project" part in the lectures and what is mentioned after each assignment). You should keep adding things to this file and adjusting your policy as you go through the sprints.

> **Reference:** See the Project Module Concepts document on Canvas in the Project module for detailed explanations and examples of each policy area.

---

## **GitHub Workflow** (start Sprint 1)
> This workflow follows the required conventions defined in Project Module Concepts and Housekeeping.
> Any deviations must be explicitly justified below.

Describe your team's Git workflow in detail. Address the following:
- What is your branch naming convention? (e.g., feature/US#-description, bugfix/issue#)
	- US#-description for User Story branches, features (does not affect main, dev, or document)
	- Task#-description for sub-tasks if needed (optional)
	- bugfix#-brief description

- When do you create branches? (e.g., for each User Story, for each task)
	- For each User Story, features (one branch for each story from the sprint backlog) 
	- For each Task if a User Story has multiple independent tasks
	- For Bug Fixes - separate branch for each bug from sprint

- What is your merge strategy? (e.g., merge commits, squash and merge, rebase)
	- The team will use the merge commits strategy to keep full branch history and visualize parallel development
	
- Who approves Pull Requests and how many approvals are required?
	- At least one team member approves Pull Requests
	- Git Master confirms approvals before merging

- When can code be merged to main? (e.g., after sprint ends, after review)
	- At the end of the sprint by the Git Master

- How do you handle merge conflicts?
	- Avoiding conflicts in shared files
	- Complex conflicts
		1. Ping teammate on Slack
		2. Resolve together
		3. Document decision
		4. Update tests
	- Daily standup: Each member will announce what they’ll be working on today. Git Master merges PRs promptly to avoid pileup. 	  Git Master will also resolve conflicts when merging if comfortable, or ask team member(s) responsible to rebase if     	  	        
	  conflicts are too complex.

> _Git workflow follows the ProjectModuleConcepts.pdf for project-specific requirements and grading. Git workflow follows the HouseKeeping.pdf for detailed workflow advice._

---

## **Unit Tests Blackbox** (start Sprint 2)
Describe your Blackbox testing policy. Include:
- What code will you test exactly (code you write, code from peers, existing code)?
- What types of tests will you write? (e.g., boundary value, equivalence partitioning)
- What is your minimum test coverage expectation?
- When are tests written? (before code, after code, during development)
- How do you ensure tests are meaningful and not just for coverage?

> _Our blackbox testing will cover the code we write for new features, the code written by peers when our work depends on it or interacts with it, and any existing code that is relevant to the functionality we are implementing or modifying. We will write tests using blackbox techniques such as equivalence partitioning to separate valid and invalid input categories, and boundary value analysis to verify behavior at edge conditions. Our minimum test coverage expectation is 4 high quality black and white box testing for the code we push for a PR. Tests will be written during development and immediately after completing a task, and bug fixes will include a test that demonstrates the failure before verifying the fix. To ensure tests are meaningful and not only written to increase coverage, each test will include clear input conditions, explicit expected results, and assertions that verify observable outcomes such as returned values, error conditions, or state changes tied to the intended behavior._

---

## **Unit Tests Whitebox** (online: start Sprint 2, campus: start Sprint 3)
Describe your Whitebox testing policy. Include:
- What code will you test exactly (code you write, code from peers, existing code)?
- What code structures will you test? (e.g., branches, loops, paths)
- What is your code coverage goal?
- How do you ensure all critical paths are tested?

> _Our whitebox testing will cover the code we write for new features, the code written by peers when it is part of shared logic we rely on, and any existing code that we modify or that directly supports the behavior we are implementing. We will test internal code structures including conditional branches, loops (including zero- and multiple-iteration cases), and important execution paths such as success paths and error/exception paths. Our code coverage goal is 4 unit tests for the code we create or update, with additional focus on achieving high coverage for critical logic. To ensure all critical paths are tested, we will identify the main decision points and failure modes in each feature and write tests that exercise each major branch and outcome, including both expected behavior and edge-case behavior._

---

## **Code Review** (start Sprint 2)
Describe your Code Review policy.

**Note:** For on-campus classes, a less formal process in Sprint 2 is acceptable, but should be updated with more rigor in Sprint 3. Online will already do a more rigor review in Sprint 2. 

### Developer Checklist (for Pull Request Creation)
Create a checklist that every developer must complete when creating a Pull Request to the dev branch. This checklist should be included in the **Pull Request description** with a description of your PR.

Example items to consider:
- [ ] Code compiles without errors
- [ ] All tests pass
- [ ] Code follows team coding standards
- [ ] Code is documented/commented appropriately
- [ ] No debugging code or print statements left in

> _Your Developer Checklist (add your own items)_
- [ ] I pulled latest dev and resolved any conflicts locally
- [ ] Code compiles (./gradlew clean build)
- [ ] All tests pass locally (./gradlew test)
- [ ] I added/updated unit tests for new behavior or bug fix
- [ ] Tests include meaningful assertions
- [ ] I did not introduce duplicate models/enums/services
- [ ] Public methods/classes have javadoc or clear comments where needed
- [ ] No debug prints/commented-out blocks/ temporary code remains
- [ ] Data persistence format is unchanged OR changes are documented and backward-compatible
- [ ] PR description explains: What, Why, How to test, and any known limitations


### Reviewer Checklist (for Code Review)
Create a checklist/questions that every reviewer must complete when conducting a code review. This checklist and the reviewer's answers must be included in the **Pull Request review comments section**.

Example items to consider:
- [ ] Code is readable and maintainable
- [ ] Logic is correct and handles edge cases
- [ ] Tests are comprehensive and meaningful
- [ ] No code smells or anti-patterns present
- [ ] Documentation is clear and accurate

> _Your Reviewer Checklist (add your own items)_
- [ ] Does this PR satisfy the user story/task acceptance criteria?
- [ ] Are edge cases handled?
- [ ] Are tests present for new/changed logic?
- [ ] Do tests assert behavior, not just execute code?
- [ ] Are failure paths tested?
- [ ] Is the code readable and maintainable?
- [ ] Any code smells/ risky patterns?
- [ ] Could this break other stories?
- [ ] Approve/Request changes.

---

## **Static Analysis** (start Sprint 3)
Describe your Static Analysis policy. Include:
- What static analysis tool(s) will you use? (e.g., CheckStyle, PMD, SpotBugs)
- What rules/checks will you enforce?
- What is your threshold for warnings/violations?
- How will you address findings?

> _The team will use CheckStyle and SpotBugs to conduct static analysis. For CheckStyle, there should be proper indentation, no trailing white spaces and braces on the same line. There should be a line length limit of 120 characters max and there should always be spaces after keywords like if, for and while. All classes and methods should have a corresponding Javadoc comment. Constants should be written in all capital letters. For SpotBugs, Strings should always be compared with .equals() and not double equal signs. The team will check for null before using an object. Streams and resources will always be closed, and mutable static fields should be avoided. All CheckStyle violations will be fixed and there should be no high priority bugs. If there are low or medium priority warnings, the team will try to keep it under 10 count. CheckStyle errors should be fixed directly, ie. add missing Javadocs, fix indentations, rename constants to follow all capital letters rule and remove imports that are not used. 
For SpotBugs, the team must fix high priority bugs and investigate medium priority bugs to see if fixing really is necessary for the program to work. Team will use best judgment in the case of low priority bugs. Tests should be run with the tool recommended, and reports will be exported. Similar violations should be fixed in bulk. The team should rerun tests to confirm that the fixes did not cause new issues._

---

## **Continuous Integration** (start Sprint 3)
Describe your Continuous Integration policy. Include:
- What triggers your CI pipeline? (e.g., every push, every PR)
- What does your CI pipeline do? (e.g., build, test, static analysis)
- What is your policy if CI fails?
- How do you ensure the main branch is always in a working state?

> _Our team is currently implementing Continuous Integration for the dev branch. The goal is to automatically check new changes before they are integrated into development. This helps us catch issues early and maintain code quality within the dev branch. The CI pipeline will be triggered whenever code is pushed to the dev branch or when a pull request targets the dev branch. This ensures that all updates are validated before being accepted into development. Once implemented, the pipeline will build the project and run automated tests to verify that the new changes do not break existing functionality. If the CI pipeline fails, the changes will not be merged into the dev branch. The developer must fix the issues and ensure all tests pass before the update can be accepted. We plan to protect the dev branch so that only successful CI builds can be merged. This will help keep the branch stable and ensure it remains in a working condition for the team._
