# Sprint Documentation Template

> **Important:** Ensure all fields are filled out in a clear and structured manner. Please use the format as shown below. For questions, use **blockquotes** and provide detailed explanations where required. 

Make sure you refer to the [Kickoff Document](#) for additional details and guidelines. 

---

## 1: Basic Information (To be completed before you start your Sprint)

### Project Information:
- **Topic Chosen**: _Martial Arts Gym Scheduler_
- **Sprint Number**: _2_
- **Scrum Master**: _Nicholas Hayter_
- **Git Master**: _Zachary Davis_

### Sprint Planning (For Sprint 1-3):
Fill out your Sprint Planning here, based on the kickoff document and your team's discussions.

#### Sprint Goal:
- **Sprint Goal**: By the end of Sprint 2, the team will develop a system that automates the logistics of the martial arts gym scheduler including room scheduling, trainer qualifications, student progression, as well as communication so staff can focus on training over administration.

#### Product Backlog & Sprint Backlog:
- **User Stories in Product Backlog**: _0_
- **User Stories in Sprint Backlog**: _15_

#### Sprint Planning Questions:
- **Why did you select these User Stories for this Sprint?**
    > _We selected these User Stories for the Sprint to start building on the topic directly. These User Stories seem to cover a great deal of the core requirements for the Martial Arts Gym scheduling system._

- **Why do you think you can complete them in this Sprint?**
    > _We think we can complete them during this Sprint due to the amount of time we have until the end of the Sprint. We have 2 weeks to complete this Sprint, so that means that each person only has to complete 2 to 3 user stories total over that 2 week sprint period._

- **How do these User Stories align with the Sprint Goal?**
    > _These User Stories align with the Sprint Goal by attempting to build a foundation for our topic selection._

- **Do you have a clear idea of the tasks needed to complete these User Stories? (If not, please notify via Slack.)**
    > _We are still working on making many of the tasks for the user stories, but we will try to get most of them written by the end of the first standup meeting._

---

## 2: During the Sprint

> Keep this section updated regularly with your meeting minutes, progress, and reflections. This will also assist you with your retrospective and contributions.

### Meeting Minutes (Daily Scrum):
Track meeting notes and progress. Fill in the table below during each Daily Scrum meeting.

| **Date** | **Who Did Not Attend** | **Meeting Notes** | **Burndown Status** (Sprint 2 onwards) | **GitHub Actions Status** (Sprint 4 onwards) | **Additional Notes** |
|----------|------------------------|-------------------|----------------------------------------|---------------------------------------------|----------------------|
| _2/4/26_   | _N/A_              | _We are still working on making sure that all tasks are written for all user stories._     | _Behind_               | _Pass/Fail_                                 | _Other relevant info_ |
| _2/6/26_   | _N/A_              | _Self-assigned user stories and tasks. Get started on updating the Quality Policy doc to make sure testing standards have been added._     | _Behind_               | _Pass/Fail_                                 | _Other relevant info_ |
| _2/9/26_   | _N/A_              | _Team still working on completing tasks/ user stories. Reminded team that we need to submit developer checklist with PRs, and reviewer checklist when approving PR. Updated QualityPolicy.md still needs to be pushed to document branch in GitHub repo._     | _Behind_               | _Pass/Fail_                                 | _Other relevant info_ |
| _2/11/26_   | _Tyler, Zachary_              | _US19 Still in progress - William. US40 Ready for testing, currently being tested by Tyler. US55 Kit did a code review, still in progress. Discussed what’s needed to be done for Nick’s User Stories- team is to focus on primary User Stories self-assigned to them. After we are done with our primary ones then we can look over what Nick has left and see if we can work on it for this sprint or just add it on to Sprint 3’s US’s._     | _Behind_               | _Pass/Fail_                                 | _Other relevant info_ |
| _2/15/26_   | _Zachary, Eyad_              | _Kit, William and Tyler : talked about the items due today as well as the documentation portions that need to be done by Wednesday. All code/branches must be merged to main tonight. Tyler volunteers to put the video together._     | _Behind_               | _Pass/Fail_                                 | _Other relevant info_ |
| _2/18/26_   | _Tyler, Zachary, Eyad_              | _Discussed and created User stories for Sprint 3, determining what the Sprint Goal was and how they aligned._     | _Behind_               | _Pass/Fail_                                 | _Other relevant info_ |

---

## 3: After the Sprint

### Sprint Review (Answer as a team)
#### Screen Cast Link:  
[Screen Cast Video](https://youtu.be/GsT0qZv1VE8)


#### Sprint Review Questions:
- **What value did you create during this Sprint?**

We built the following features:
#### 1. Public class scheduling:
Owners can schedule classes and the system automatically assigns available rooms and qualified trainers, preventing double-bookings.
#### 2. Trainer dashboard: 
Trainers can see which students are ready for belt testing based on attendance and time requirements.
#### 3. Student notes: 
Trainers can write notes about students to track their progress over time.
#### 4. Belt rank management: 
Owners can update belt ranks for students and trainers.
### 5. Appointment booking: 
Trainers can offer private sessions and customers can book them without conflicts. 
### 6. Trainer availability: 
Trainers set their weekly schedules so the system knows when they can teach.

- **Do you feel you worked enough and met expectations?**
    > _Yes, We delivered quality work on the user stories we completed. Everyone wrote tests, did code reviews, and documented their code properly._

- **Did you meet the customers’ expectations? Why or why not?**
    > _We met expectations on the high-priority features. The class scheduler and student tracking system work well and solve real problems for the gym. We finished about half of the user stories for this sprint that represent the core functionality and the rest will be done in Sprint 3._

---

### Sprint Retrospective (Answer as a team, based on evidence)
Provide clear answers based on your team’s actual data and performance.

- **Did you meet your Sprint Goal?**
    > _Mostly yes. Our goal was to automate gym logistics including room scheduling, trainer qualifications, and student progression. We successfully built the room scheduling system, trainer qualification checking, and student progression tracking._

- **Did you complete all User Stories in the Sprint Backlog?**
    > We completed most of the planned work. Out of 15 user stories planned for the sprint, we fully completed 8 stories:
#### Completed User Stories: 
- US#19 - Public class scheduling
- US#40 - Trainer dashboard
- US#53 - Trainer notes
- US#54 - Student inventory management
- US#55 - Belt rank assignment
- US#57 - Class enrollment rules
- US#58 - Private appointment booking
- US#60 - Trainer availability

- **If not, what went wrong?**
    > _No, we completed 8 out of 15 user stories. We lost a teammate mid-sprint, which reduced our capacity significantly. The remaining stories also turned out to be more technically complex than we initially estimated, requiring more time per story than planned. Despite these setbacks, we're pleased with the quality of the work we delivered and feel more prepared to estimate accurately going forward._

- **Did you work at a consistent rate or velocity?**
    > _Yes, we started on time for this sprint and had good organization during the beginning of it._

- **Did you deliver business value and what was it?**
    > _For this sprint, the team was able to deliver several business values such as training quality improvement through data present in the trainer dashboard, minimization of scheduling errors with the trainer assignment feature, training continuity provided by the trainer notes feature, gym safety standards enforcement by the class enrollment rules feature and additional revenue stream by giving users the ability to sign up for public class._

- **Did you follow the Scrum process (e.g., moving tasks, updating boards, etc.)?**
    > _Yes, the team moved tasks around the board if it was deemed in progress, ready for testing and closed._

- **Is there anything you could improve for the next Sprint? (For the last Sprint mention what you would do if you were to continue)**
    > _If there’s anything we can improve on, it’s probably to aim for due dates when we’d like for a user story to be done and ready for testing. This will give the team more time and room to troubleshoot and deal with any issues that need to be worked on._

- **How do you feel about the Sprint? (Team optimism pulse)**
    > _The coding demands for this Sprint were a little bit more demanding. We also lost a teammate and even though we're down a person, everyone pitched in without hesitation._

---

### Burndown Chart (For Sprint 2 and 3):
Please include a screenshot of your Burndown chart here, and provide a detailed analysis. 
![Burndown Chart](BurndownChart_Sprint2.png)
- **Analysis of Burndown**: _Why does it look like this? What would you improve?_

> _The burndown chart looks like this because task progress was put into testing before being closed near the Sprint’s end. Even if tasks were already completed, we didn’t have our code reviews finished until the end. We could improve closing User Stories, having code reviews done earlier if needed._

---

## 4: Contributions (Document each team member’s contributions for the Sprint)

### Team Member [Kit Siegel]

#### Consistency and Effort:
- **Did you work consistently and contribute enough to the project?**
    > _Yes, I worked on the user stories I assigned myself and I did code reviews for my team._

- **What business value did you deliver personally?**
    > _I created a dashboard for the trainer that shows each student’s class attendance, belt progression and readiness for advancement. I also added an option for trainers to add notes on their students to be able to track their progress._

#### GitHub Links to Work:
Please provide the links to your key contributions on GitHub. Include **commits, pull requests**, and other important work items.

- **GitHub Commits (Up to 5)**
    - [Commit 1](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/23/changes/53eaa69d02c80a6a73718cda7fb44a2cc7fe2143) - _US#40 Added Student.java interface to define student properties: ID, name, email, phone, belt rank, enrollment data_
    - [Commit 2](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/26/changes/202e2eb0fb301eeabb8fe33a58c547649b72dc67) - _US#53 Add trainer notes feature for tracking student progress_

- **GitHub Pull Requests (Up to 3)**
    - [PR 1](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/26) - _US#53 PR to add trainer notes feature that allows trainers to write and save notes about each student_
    - [PR 2](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/23) - _US#40 PR to add a trainer dashboard showing student information and belt progression_

- **GitHub Unit Tests (Up to 3, start in Sprint 2)**
    - [Test 1](https://github.com/amehlhase316/SER316-S26A-Rhine/blob/US%2340-Trainer-Dashboard/src/test/java/memoranda/BBEligibilityServiceTest.java) - _Blackbox test using equivalence partitioning to verify students are eligible for belt advancement only when they have attended at least 20 classes at their current belt and have held that belt for at least 3 months._
    - [Test 2](https://github.com/amehlhase316/SER316-S26A-Rhine/blob/US%2340-Trainer-Dashboard/src/test/java/memoranda/WBEligibilityServiceTest.java) - _Tests all internal code paths in EligibilityService to ensure every method handles null inputs, boolean conditions, loops, and counter updates correctly._

- **Code Reviews (Up to 3, start in Sprint 2)**
    - [Review 1](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/21#issuecomment-3902460929) - _Reviews US#58 on the appointment booking system_
    - [Review 2](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/24#pullrequestreview-3803076866) - _Reviews US#55 on assigning and updating belt ranks_

### Team Member [William McCracken]

#### Consistency and Effort:
- **Did you work consistently and contribute enough to the project?**
    > _Yes, I completed User Story 19, participating in Slack and code reviews._

- **What business value did you deliver personally?**
    > _I incorporated a public class scheduler which allows the owner to schedule public classes for a room and trainer based on date, time, and training rank._

#### GitHub Links to Work:
Please provide the links to your key contributions on GitHub. Include **commits, pull requests**, and other important work items.

- **GitHub Commits (Up to 5)**
    - [Commit 1](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/b1e3ee55592264801650cdc112998232a5fc04c8) - _Task 93 for creating a public class scheduling UI_
    - [Commit 2](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/441c4698c74d667f94dc0f3985907146c2c602ba) - _Task 94 for verifying user input before room and trainer assignment_
    - [Commit 3](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/cd6c3ea0675b2c163e8af27da43188852a83d86d) - _Task 95 for room creation and scheduling information_
    - [Commit 4](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/601a819f753712bf57a235d7bb84003ef450be3a) - _Task 96 for trainer scheduling information_
    - [Commit 5](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/fd1f44fbdcdb9cfda47fd643cf37e1ed5de8862a) - _Task 97 error handling when no rooms or trainers are available to schedule_

- **GitHub Pull Requests (Up to 3)**
    - [PR 1](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/25) - _User Story 19 public class scheduler_

- **GitHub Unit Tests (Up to 3, start in Sprint 2)**
    - [Test 1](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/16659c5b54a464b958d31bb01564907bf92e1464) - _User Story 19 Black-Box and White-Box testing_

- **Code Reviews (Up to 3, start in Sprint 2)**
    - [Review 1](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/20) - _User Story 54 review on inventory rights_

### Team Member [Eyad Ghanem]

#### Consistency and Effort:
- **Did you work consistently and contribute enough to the project?**
    > _Yes, I have completed 2 user stories. The first one is US#58, it is responsible for creating private appointment slots for trainers to be booked by customers in addition to implementing customer booking system. The second one is US#60, it is responsible for setting weekly availability of trainers to be checked during class assignments. Besides, I contributed to slack to ensure there is no overlap with teammates._

- **What business value did you deliver personally?**
    > _I created AppointmentSlot class that allows trainers to create appointment slots for one-on-one sessions, and customers can book them through the system. The double-booking prevention feature automatically blocks slots that are already taken. I also extended the trainer class and added their weekly availability. I did unit tests (black box and white box) for the above user stories to ensure that they worked as expected._

#### GitHub Links to Work:
Please provide the links to your key contributions on GitHub. Include **commits, pull requests**, and other important work items.

- **GitHub Commits (Up to 5)**
    - [Commit 1](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/1ba4548801fcfad49eaa70d184979f72816eca20) - _Task #80: creating trainer appointment feature_
    - [Commit 2](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/b2f711d9695ac0d81ad796e55119c00989d755e5) - _Task #81: Adding booking system_
    - [Commit 3](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/5afe5fc4f2465f6a68757cdae13b2db27bf7ad82) - _Task #86 and #87: Implementing logic to check trainer availability during class assignment_

- **GitHub Pull Requests (Up to 3)**
    - [PR 1](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/21) - _User story #58 - Trainer appointment slots and booking system_
    - [PR 2](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/22) - _User story #60 - Trainer availability logic_

- **GitHub Unit Tests (Up to 3, start in Sprint 2)**
    - [Test 1](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/c176341d8b79db81525fb1e700589afa0fbfa517) - _Black box test for AppointmentSlot class_
    - [Test 2](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/642cf3ce2e4689406684a3b915c67e5015cd7eca) - _White box test for AppointmentSlot_
    - [Test 3](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/2ced89f602800363d228905b00f5c1bfc25be264) - _Black box test for TrainerAvailability_

### Team Member [Zachary Davis]

#### Consistency and Effort:
- **Did you work consistently and contribute enough to the project?**
    > _No, I did not. In the beginning, I worked on my US’s almost every day. However, towards the middle/end, I was unable to keep the same working pace. Also, my US was accomplished by another US. So, I did not feel like I contributed much._

- **What business value did you deliver personally?**
    > _None. My US and PR did not make it to dev or main. I did not contribute to the customer, but felt like I contributed to the team by being “Git Master.”_

#### GitHub Links to Work:
Please provide the links to your key contributions on GitHub. Include **commits, pull requests**, and other important work items.

- **GitHub Commits (Up to 5)**
    - [Commit 1](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/20/changes/45a366588ae9a3b028a664367c3467e14401405d) - _Added getters and setters to Trainee.java_
    - [Commit 2](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/20/changes/d672e54d2aab6b8f05745cc7da5900ab780ca61b) - _Created TraineeRepository.java as in-memory storage_
    - [Commit 3](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/20/changes/a07242ef06b0343e94b8fc5254688c37056912d1) - _Added final method to BlackBox testing class_
    - [Commit 4](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/20/changes/b18d7713f22cb909b2a4fe5bcba6deed74cfa8e9) - _Created WhiteBox testing class_

- **GitHub Pull Requests (Up to 3)**
    - [PR 1](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/20) - _Created PR request to review my US_

- **GitHub Unit Tests (Up to 3, start in Sprint 2)**
    - [Test 1](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/20/changes/a07242ef06b0343e94b8fc5254688c37056912d1) - _Final method of BlackBox test. Includes the following method tests: add(), retrieve(), delete(), size()_
    - [Test 2](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/20/changes/b18d7713f22cb909b2a4fe5bcba6deed74cfa8e9) - _Complete WhiteBox test class_

- **Code Reviews (Up to 3, start in Sprint 2)**
    - [Review 1](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/25) - _Reviewed William’s US19_

### Team Member [Tyler Prim]

#### Consistency and Effort:
- **Did you work consistently and contribute enough to the project?**
    > _I contributed, but not as consistently as I should have. I made strong progress early and late in the sprint, but I should have completed at least a few tasks more steadily throughout the middle._

- **What business value did you deliver personally?**
    > _I implemented the logic for owners to update belt ranks and enforce belt-based rules. I also added class-level enrollment logic, including eligibility checks based on belt rank and time requirements._

#### GitHub Links to Work:
Please provide the links to your key contributions on GitHub. Include **commits, pull requests**, and other important work items.

- **GitHub Commits (Up to 5)**
    - [Commit 1](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/5ebb0abc3354f2c6fa0ca1346cf18dc0cfec44e2) - _US#57: Enrollment rules + supporting UI logic_
    - [Commit 2](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/b1d42fa3900b0a8753e96beb3f96538a962c55b8) - _US#55: Added belt-rank setter support for Trainer_
    - [Commit 3](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/473f8b2c1330d8ffabc0fd28d5b6fc5405e1f66f) - _US#55: Belt rank enum + core belt logic_

- **GitHub Pull Requests (Up to 3)**
    - [PR 1](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/24) - _US#55: Belt rank assignment + belt logic_
    - [PR 2](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/27) - _US#57: Class enrollment rules_

- **GitHub Unit Tests (Up to 3, start in Sprint 2)**
    - [Test 1](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/473f8b2c1330d8ffabc0fd28d5b6fc5405e1f66f) - _US#55: Black-box and white-box tests_
    - [Test 2](https://github.com/amehlhase316/SER316-S26A-Rhine/commit/5ebb0abc3354f2c6fa0ca1346cf18dc0cfec44e2) - _US#57: Tests to ensure enrollment rules are enforced_

- **Code Reviews (Up to 3, start in Sprint 2)**
    - [Review 1](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/26) - _Reviewed Kit’s US#53 PR_
    - [Review 2](https://github.com/amehlhase316/SER316-S26A-Rhine/pull/23) - _Reviewed Kit’s US#40 PR_


---

## 5: Sprint Completion Checklist (optional)

Before submitting your Sprint deliverables, make sure to check the following items:

- [ ] This document is complete and well-formatted.
- [ ] Your software is on the main branch on GitHub, it is tested and compiles/runs.
- [ ] Your document is on your GitHub repository.
- [ ] Read the Kickoff Document again to ensure you followed all instructions.
- [ ] User Stories that were not completed have been moved to the next Sprint’s backlog.
- [ ] Quality Policies are up-to-date and accurate.
- [ ] Individual Sprint Surveys have been submitted (one per team member).
  - [ ] Team member 1
  - [ ] Team member 2
- [ ] The original template has been copied for the next Sprint (except for the last Sprint).
- [ ] New User Stories for the next Sprint are added and well-defined.

#### For the next Sprint:
- [ ] New User Stories have acceptance tests and initial tasks.
- [ ] The Taiga board is up-to-date.
- [ ] Tasks for the next Sprint are clearly defined.

---

### Additional Notes:
- Please ensure that the links are clickable and lead directly to relevant content.
- Double-check formatting to ensure easy readability and grading.

