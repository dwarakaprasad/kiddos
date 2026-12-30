# Kiddos v1: Functional Requirements

Status: **Final, approved 2026-12-29**. Terms in capitals are defined in [GLOSSARY.md](../GLOSSARY.md).

## 1. Purpose

Help Family Members stay consistent with things they do, or find difficult, by setting Goals, tracking them with Evidence and rewarding achievement. When features compete, quick check-ins take priority over richer analytics.

## 2. Installation and Families

- 2.1 The app runs on a laptop or desktop PC in the home (Raspberry Pi may follow later) and is used over the home network. There is no public sign-up and no billing.
- 2.2 One installation can hold any number of Families. Families cannot see each other.
- 2.3 The Admin creates Families, invites each Family's first Parent, and handles backups and Purges.
- 2.4 The Admin sees Family names and Parents' emails, but no Goals. The same person may also be a Parent.
- 2.5 Whoever controls the computer could still open stored data directly.

## 3. Members and Roles

- 3.1 v1 has two Family Roles: Parent and Child. New Roles can be added later by defining their permissions; the framework stays simple.
- 3.2 A Family can have several Parents with equal authority. Each person belongs to one Family.
- 3.3 Invitations are a link or QR code. Sending them by email is optional and needs email to be set up by the Admin.
- 3.4 Parents create Child profiles: nickname, birth year and avatar.
- 3.5 Parents sign in with email and password; Children with name and PIN.
- 3.6 The Role chooses the interface:
  - **Child**: today's Goals, large check-in buttons, Bounty progress, own reports, simple wording. One version for all ages.
  - **Parent**: own Goals, Children's Goals, Review queue, Bounties and reports.

## 4. Goals

- 4.1 A Goal belongs to one Member and has one Goal Type. It can carry a note on why it is difficult.
- 4.2 v1 has two Goal Types: Habit Goal and Target Goal. More can be added later.
- 4.3 Parents set Children's Goals. Parents set their own Goals without approval.
- 4.4 A Habit Goal has an expected frequency (such as 5 days a week) and may have no end date.
- 4.5 A Target Goal has a starting value, a target value, a unit and a target date.
- 4.6 A Goal can be changed midway. Changes apply from that day on and leave past results untouched. The Child is shown what changed.
- 4.7 A Goal ends as achieved, not achieved or stopped. A missed target can be extended or restarted as a new Goal.

## 5. Check-ins, Evidence and Review

- 5.1 Evidence can be a photo or screenshot, a number, a text note or a "done" tick. The Goal's creator chooses which is required.
- 5.2 Each Member checks in on their own Goals. A Parent can check in for a Child too young to do so.
- 5.3 A Child's Check-in counts once a Parent approves it. A Parent can turn Review off for a Goal.
- 5.4 A rejection carries a short reason, and the Child can resubmit. Pending Check-ins show as "awaiting review", not as missed.
- 5.5 A Parent's own Check-ins count immediately through Self-attestation.
- 5.6 A Check-in can be dated by hand up to 2 days back.
- 5.7 Check-ins can be recorded offline and sync once back on the home network. They count towards the day they were recorded, however late they sync. Everything else needs the home network.
- 5.8 A Parent can mark Excused Days on their Children's Goals and their own.

## 6. Measuring progress

- 6.1 Consistency = completed ÷ expected Check-ins, leaving out Excused Days. It can exceed 100%.
- 6.2 Extra effort in one week does not hide a missed week: average Consistency is always shown with weeks met, such as "100% average, goal met in 1 of 2 weeks".
- 6.3 Target Progress = share of the distance from start to target. From 80 kg to 75 kg, a reading of 78 kg is 40%.
- 6.4 Target Progress can be negative. In the same example, 81 kg is -20%.
- 6.5 A Target Goal also shows whether the Member is on pace for the date.

## 7. Bounties

- 7.1 A Goal has at most one Bounty, described freely (game time, money, dinner). It is optional on a Parent's own Goals.
- 7.2 Its condition is set upfront, such as "at least 80% Consistency over 4 weeks" or "reach the target by the date". A Habit Goal without an end date can carry a Bounty over a fixed period.
- 7.3 It is all or nothing: no points or partial payouts.
- 7.4 It moves from promised to earned to given. A Parent marks it given; the app does not move money or control game time.
- 7.5 Earned Bounties not yet given stay visible to Parent and Child.
- 7.6 A Parent can make the condition easier or harder midway. The Child is shown the change.

## 8. Visibility

- 8.1 Parents see all their Children's Goals. A Child sees only their own.
- 8.2 A Parent's Goals are visible only to that Parent, including from other Parents.
- 8.3 A Parent can share their own Goal, or a Child's Goal, with chosen Members. Sharing is off by default and reversible.

## 9. Reports

- 9.1 Parents and Children run reports on demand for any date range. There are no scheduled reports.
- 9.2 **Goal Report**: progress for the period, change since the previous period, weeks met, missed and Excused Days, and Bounty status.
- 9.3 **Individual Report**: one Member's overall progress across all their Goals. Habit and Target Goals are summarised side by side (such as "4 of 6 Goals on track, 1 improving, 1 slipping"), then listed one by one. There is no single combined score.
- 9.4 A Child can run both reports on their own Goals only, presented in simple, encouraging wording.
- 9.5 Reports are shown on an interactive Dashboard, where the Member picks the date range and Goal. There is no PDF download.
- 9.6 Reports follow the visibility rules in section 8.
- 9.7 The Individual Report gives each Goal one Goal Status for the chosen period:
  - **On track**: a Habit Goal with Consistency of 80% or more, or a Target Goal on pace for its date.
  - **Improving** or **slipping**: not on track, but better or worse than the previous period.
  - **Unchanged**: not on track, and the same as the previous period or with no previous period to compare.

## 10. Reminders

- 10.1 In-app only: what is due today, Check-ins awaiting Review, and Bounties not yet given.

## 11. Removal and backup

- 11.1 A Parent can Remove Evidence, a Goal or a Child's profile. This hides it without destroying it.
- 11.2 Removing Evidence keeps the Check-in's result.
- 11.3 Only the Admin can Purge Removed items, after taking a backup. The Admin sees only the item's type, Family and removal date, never its content.
- 11.4 A Parent can restore something they Removed until it is Purged.
- 11.5 A Parent can export their Family's data, subject to section 8.

## 12. Out of scope for v1

Hosted service and billing; Children proposing Goals; Roles beyond Parent and Child; membership of several Families; one-off tasks and chores; video Evidence; fitness device and app connections; points and partial Bounties; scheduled or emailed reports; PDF reports; phone push notifications; built-in access from outside the home; age-specific Child interfaces.
