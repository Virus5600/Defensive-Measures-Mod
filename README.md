<div align="center" style="text-align: center">
	<img src="https://img.shields.io/github/actions/workflow/status/Virus5600/Defensive-Measures-Mod/build.yml?logo=gradle&amp;label=Build%20Check" alt="GitHub Actions Workflow Status">&nbsp;&nbsp;&nbsp;&nbsp;
	<img src="https://img.shields.io/github/actions/workflow/status/Virus5600/Defensive-Measures-Mod/fabric.yml?logo=gradle&amp;label=Fabric%20Test%20Runner" alt="GitHub Actions Workflow Status">&nbsp;&nbsp;&nbsp;&nbsp;
</div>

<br>

<div align="center" style="text-align: center">
	<img src="https://img.shields.io/modrinth/v/defensive-measures?logo=modrinth&amp;label=Latest%20Modrinth%20Release" alt="Modrinth Version">&nbsp;&nbsp;&nbsp;&nbsp;
	<img src="https://img.shields.io/curseforge/v/700629?logo=curseforge&amp;label=Latest%20CurseForge%20Release" alt="CurseForge Version">&nbsp;&nbsp;&nbsp;&nbsp;
	<img src="https://img.shields.io/github/v/tag/Virus5600/Defensive-Measures-Mod?include_prereleases&amp;sort=semver&amp;logo=github&amp;label=Latest%20GitHub%20Tag" alt="GitHub Tag">&nbsp;&nbsp;&nbsp;&nbsp;
	<img src="https://img.shields.io/github/v/release/Virus5600/Defensive-Measures-Mod?logo=semanticrelease&amp;label=Latest%20Release" alt="GitHub release (latest by date)">&nbsp;&nbsp;&nbsp;&nbsp;
</div>

<br>

<div align="center" style="text-align: center">
	<a href="https://modrinth.com/mod/defensive-measures"><img src="https://img.shields.io/modrinth/dt/defensive-measures?logo=modrinth&amp;label=Modrinth%20Downloads" alt="Modrinth Downloads"></a>&nbsp;&nbsp;&nbsp;&nbsp;
	<a href="https://www.curseforge.com/minecraft/mc-mods/defensive-measures"><img src="https://img.shields.io/curseforge/dt/700629?logo=curseforge&amp;label=CurseForge%20Downloads" alt="CurseForge Downloads"></a>&nbsp;&nbsp;&nbsp;&nbsp;
	<a href="https://github.com/Virus5600/Defensive-Measures-Mod/releases"><img src="https://img.shields.io/github/downloads/Virus5600/Defensive-Measures-Mod/total?logo=github&amp;label=GitHub%20Downloads" alt="GitHub Downloads (all assets, all releases)"></a>&nbsp;&nbsp;&nbsp;&nbsp;
</div>

<br>

<div align="center" style="text-align: center">
	<img src="https://cf.way2muchnoise.eu/versions/700629.svg" alt="CurseForge Versions">&nbsp;&nbsp;&nbsp;&nbsp;
</div>

<br>

<div align="center" style="text-align: center">
	<img src="https://raw.githubusercontent.com/Virus5600/Defensive-Measures-Mod/refs/heads/main/Defensive%20Measures%20Add-On%20Banner.png" alt="Defensive Measures Banner" width="100%">
</div>

<br>

<div align="center" style="text-align: center">
	<a href="https://fabricmc.net/">
		<img
			src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/supported/fabric_64h.png"
			alt="Available on Fabric"
			width="200">
	</a>
	<a href="https://quiltmc.org/">
		<img
			src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/supported/quilt_64h.png"
			alt="Available on Quilt"
			width="200">
	</a>
</div>

<hr>

# Defensive Measures

Defensive Measures is a mod that allows players to place defensive turrets and traps to protect
themselves, their creations, positions, and so on. The mod adds **_Towers/Turrets_**,
**_Traps_**, **_Entities_**, **_Structures_**, **_Villager Variants_**,
and **_Items_** to the game, which opens a lot of new capabilities, ideas, and creative
imaginations for the players to explore.

## Features & Requirements

### Features
- **Turrets (Tiers 0–3):** Automated defensive emplacements that target hostile mobs (and rival scoreboard teams) with custom models, animations, and repair/buff items:
  - **Tier 0:** Dirt Turret, Pellet Turret
  - **Tier 1:** Ballista, Cannon Turret, MG Turret
  - **Tier 2:** Anti-Air (AA) Turret, Flame Turret, Missile Turret
  - **Tier 3:** Trebuchet Platform *(long-range parabolic artillery that can lob almost any block as ammo)*
- **Traps & Defenses:** Bolt Heads, Electric Fences, Anti-Personnel Mines (M14), and Anti-Tank Mines (Hawkins — placeable or throwable).
- **Custom Crafting Workbenches:** Turret Assembly Station (7×7), Workshop (9×9), and Fabrication Matrix (9×9), each with a built-in Blueprint recipe book.
- **Equipment & Tools:** Turret Remover *(relocate turrets while keeping HP, level, effects, and loaded ammo)* and Iron / Netherite Metal Detectors *(locate hidden traps and mines)*.
- **Structures & Villager Variants:** Planned defensive structures and specialized villagers *(coming in `v1.5-beta`)*.
- **Datapack & Mod Support:** Customizable block-projectile physics and damage via datapacks (`block-projectiles.json`), plus bundled **Xaero's Minimap / World Map** icon support.

### Requirements
<!-- REQUIREMENTS:START -->
- **Minecraft:** `26.3`
- **Java:** `25` or higher
- **Mod Loader:** [Fabric Loader](https://fabricmc.net/) (`>= 0.20.1`) or [Quilt](https://quiltmc.org/)
- **Required Dependency:** [Fabric API](https://modrinth.com/mod/fabric-api) (`>= 0.169.0+26.3`) *(or Quilted Fabric API on Quilt)*
- **Optional:** [Mod Menu](https://modrinth.com/mod/modmenu), [Xaero's Minimap](https://modrinth.com/mod/xaeros-minimap) / [Xaero's World Map](https://modrinth.com/mod/xaeros-world-map)
<!-- REQUIREMENTS:END -->

## Mod's Roadmap

Defensive Measures is an extensive mod focused primarily on the implementation of **defensive measures**
such as defensive emplacements, turrets, barriers, and traps. As such, many ideas have
accumulated in the dev's usually quiet frontal lobe. Below are the plans for the mod.

### BETA RELEASE

- [x] v1.0-beta: T1 turrets
- [x] v1.1-beta: T2 turrets
- [ ] v1.2-beta: Mojmap migration + (if possible) T3 turrets + Setup animations + T0 turret(s)
- [ ] v1.3-beta: T3 turrets (if not implemented in 1.2-beta) + Trap Degradation mechanic + Easter Egg + Repair Station + Catapult Tower (T2) + Scorpion (T1) + Move Ballista to T2
- [ ] v1.4-beta: Entity Whitelist, Filter List, & Priority List
- [ ] v1.5-beta: Structures and Villager Variants

### RELEASE UPDATES
- [ ] v1.0.0 Official Release
- [ ] v1.1.0 "Levels & Evolutions Update"
  - [ ] Levels 1 to 3
  - [ ] Evolution 1 & 2
- [ ] v1.2.0 "Mods Update"
  - [ ] Turret mods (chips that could be used on turrets to improve some of their attributes like range, damage, rof, etc.)
  - [ ] On-hover HUD which shows stats (HP, Ammo, Mods)
  - [ ] Interact GUI which shows detailed information of the turret alongside mod slots and ammo slots.
    - [ ] A help button (denoted by a "?") that shows what items can be used as an ammo, healable, or effect source.
- [ ] v1.3.0 "Marine Update"
  - [ ] Torpedo Turret (Courtesy of my cousin: ***[REDACTED]***)
  - [ ] Depth Charge Station (Courtesy of my cousin: ***[REDACTED]***)
  - [ ] Hedgehog Mortar
  - [ ] Aquatic Mines
- [ ] v1.4.0 "Drone Update"
  - [ ] Defensive Mobile Drones that follow the player (needs a charging station). (Courtesy of my cousin: ***[REDACTED]***)
    - [ ] Modular Weapon
  - [ ] Repair Drones
  - [ ] Drone Turrets

## AI Disclosure/Transparency

This mod is hand-crafted and not ***entirely*** AI-generated. All content, including the majority of
the code, assets, and documentation, is created by the mod author and contributors. The mod
development process involves human creativity, design, and programming skills.

While AI tools may be used for certain tasks, such as code formatting, code rechecking, idea generation,
moral support, Fabric and Minecraft documentation lookup, and other non-creative tasks, the core development
and content creation are done by humans. Listed below are all the tasks that AI tools are used for in this mod,
along with what AI tools are used for each task.

<details>
<summary><b>Click to view full AI usage breakdown</b></summary>

### Code Formatting
Built-in IDE feature (IntelliJ) for formatting and auto-completion. As the author/developer is unsure whether
the IDE is using AI for the auto-completion and code suggestion, it will be added to the list of AI usage to
be transparent.

### Code Rechecking
Copilot for code rechecking and suggestions (in PRs). While Copilot is used to push some fixes on certain
parts, the author/developer always reviews and approves the changes before merging them into the main
codebase.

On some instances, Claude is also used to recheck code snippets to see if there's some better way to
implement or optimize the code. There would also be times when the code will be improved by Claude and/or
Gemini, but the author/developer will always review and approve the changes before merging them into the main
codebase by reading each and every line and understanding what's happening and if it is better than the
current implementation and if the changes won't break anything or if said code is rigid.

Rigid code that is suggested by the AIs, if better than the current implementation, will be implemented
and abstracted manually by the author/developer to ensure that the code is not rigid and can be easily
modified in the future, and could be easily extended to add more features without breaking the current
implementation.

### Idea Generation
Ideas flow in naturally from the author/developer's mind. Theme checking, idea validation, and research
are done by the author/developer to ensure the ideas are feasible and align with the mod's vision. One such
example of a feature that's now implemented in the mod is the Anti-Tank Mine (Hawkins Grenade was raised
by Gemini as a landmine suggestion alongside the M14 Toepopper).

Originally, the landmine is just a singular instance and without AT or AP classifications. The suggestion
raised by Gemini allowed the author/developer to explore the idea of having a landmine that can be
classified as AT or AP, which led to the separation of the AT Landmine and AP Landmine, which also opened
the possibility for more AT and AP landmine variations than just a generalized landmine.

On some occasions, the author/developer would also have ideas and given that AIs are just statistical
models, they could end up validating an idea proposed by the author/developer even though it is a horrible
one or will have a bad execution. As such, the author/developer would go out of their way to ensure that
the idea is "good" and will work well by asking for feedback through external means. One such example is
an idea of implementing an advancement related to the Bloody 100th, which was, for the author/developer,
sounded good (due to the dev being sleep deprived after coding for 2 days straight) but was extremely
horrible as it instead sounds like glorifying the horrible side of how they got their title instead of
actually giving them the recognition the author/developer was initially thinking.

In detail, the advancement is supposed to be acquired by the player when the AA Turret (designed to look
like the German Flak 88) is placed and the player is able to shoot down 100 Phantoms (representing the
100th's ability to shoot down 100 aircraft). However, the advancement is instead scrapped in favor of a
suggestion made by someone in Reddit, focusing on the Battle of Britain, referencing ["London Can Take
It"](https://github.com/Virus5600/Defensive-Measures-Mod/issues/66) by shooting down 100 Phantoms with a
different variant of an AA Turret (modelled after an allied AA Turret).

### Moral Support
There are several instances wherein the author/developer was stuck on certain problems and/or issues and
needed someone to talk to. This comes from the AIs (ofc, there's also the friends and family but they
aren't available all the time); specifically Gemini and Claude. On some occasions, the author/developer
would also work on the mod for extended periods of time and would need someone to talk to, which is where
the AIs come in. The AIs are always available and can provide support and guidance when needed. Think of
this section as the author/developer using them like a chatbot talking about nonsense and random stuff.

### Fabric and Minecraft Documentation Lookup
While documentation is available online, there would be times when the author is "blind" and would miss
certain stuff (Yes, I missed the rendering section in the Fabric Wiki and Gemini insisted it existed. I was
wrong and Gemini was right). The AIs are used to look up the Fabric and Minecraft documentations to ensure
that the author/developer is not missing anything. Links to the sources are always requested to confirm the
information. Otherwise, the author/developer would have been stuck on a lot of stuff already.

### Grammar and Spelling

With English being the author's second language, there would be times when the author/developer would ask
the AIs to double check their grammar and spelling to ensure that the documentation is clear and
understandable. This README is one such example where the author/developer asked the AIs to check the
grammar and spelling to ensure clarity and understandability... and for correct spelling of various words
that still confuses the author despite using it several times already (i.e. "ocassions" instead of
"occasions", and so on, and also typos).

### Brainstorming Solutions

As someone who still values carefully "hand-crafted" works, and someone who needs efficiency and reasonable
output to maintain the mod's momentum, the developer has been using Gemini (specifically, Antigravity
in JetBrains with Neon - High) to capture bugs and review possible edge-cases. Solutions, while some
are suggested by Gemini, are still going through the developer to personally verify and review, allowing
the developer to catch implementations that may possibly hinder the path to the developer's goal for said
feature. As such, some solutions in the code now contain AI-generated code that is rigorously reviewed
before being approved for the agent's implementation. As of the writing of this section (December 24, 2026),
the code only contains minimal agentic code (less than 5%), all of which are approved by the developer before
implementation. The majority of the time, the developer still hand-types the solution. At times, the solution
comes from the agent and is written by the developer, adding improvements here and there; other times, the
code is written by the agent while the solution is from the developer.

This means that yes, the code now contains **AI-generated code**, albeit in small amounts.
</details>

---

This list will be updated as the mod development progresses and more tasks are added or removed from this
AI usage list. The author/developer is committed to transparency and will provide updates on the AI usage
in the mod development process.

## SUPPORT ME

[![ko-fi](https://ko-fi.com/img/githubbutton_sm.svg)](https://ko-fi.com/D1D6BFRR3)
<br><br>
<a href="https://www.paypal.me/satch5600"><img src="https://raw.githubusercontent.com/Virus5600/Defensive-Measures-Add-on-Guide/refs/heads/main/public/images/UI/paypal_donate.png" height="30px"></a>

## Server Hosting Partner

Want to play **Defensive Measures** with friends? Rent a server with **RealisticNode** and use code **`DEFENSIVE-MEASURES`** for **10% off**!

[![Rent a RealisticNode Server - 10% Off with code DEFENSIVE-MEASURES](RealisticNode%20Affiliation%20Banner.png)](https://realisticnode.com/defensive-measures)
