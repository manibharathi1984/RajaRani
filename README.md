# Raja Rani: Chor Sipahi Game

An original Android recreation inspired by the visual presentation and core party-game flow of the reference game named **Raja Rani: Chor Sipahi Game**.

## Project decisions
- Android app; the first delivery target is a debug APK.
- 3 to 8 players.
- For 3 players, the confirmed roles are King, Police, and Thief.
- Online multiplayer will use separate phones joining the same room; room creation/joining and private role delivery are planned.
- Visual direction: premium royal-purple / deep-plum environments, antique-gold framing, ornate palace details, animated character reveals, and polished game transitions.
- All artwork and UI assets created for this project must be original. Reference screenshots are used only to understand layout, visual hierarchy, and game flow; do not copy the original app's images, logos, or source assets.

## Reference flow to study
1. Home screen with create-room and join-room actions.
2. Room lobby with room code and player seats.
3. Private role-card reveal.
4. Police suspect selection.
5. Caught / escaped result and round score.
6. Match winner screen.

## Gameplay rules still awaiting owner confirmation
Role combinations and scoring for player counts above three, round scoring, and any special rules must be supplied or approved by the project owner before implementation. Do not infer or silently adopt another game's point table.

## Development status
- Initial Android project scaffold committed to main.
- First UI prototype includes player-count selection (3–8), Create Room, Join Room, and a visual lobby preview.
- Online room networking, secret-role gameplay, final character artwork/animation, and scoring are not implemented yet.
- A single Android CI workflow is configured to build and upload the debug APK.
