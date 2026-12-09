# Project 5 - CharacterExplorer

Submitted by: **Brandon Vargas**

**CharacterExplorer** is an Android application that uses the Rick and Morty API to display characters with their images, names, species, and statuses, allowing users to browse through characters sequentially using the CodePath AsyncHTTPClient library.

Time spent: **10** hours spent in total.

## Application Features

The following **required** functionality is completed:

- [x] **API Integration**: Makes an API call to the Rick and Morty API using CodePath AsyncHTTPClient.
- [x] **Data Display**: Displays at least three pieces of data for each API entry (Name, Species, Status, and Image).
- [x] **Interactive Navigation**: Includes a working "Next Character" button that requests a new API entry (cycling IDs 1 through 20) and updates the displayed information.
- [x] **Loading & Error Handling**: Displays loading states and handles network or parsing failures gracefully without crashing.

The following **optional** features are unimplemented:
- [ ] Additional filtering or search functionality.
- [ ] Favorites list.

## Walkthrough Video

<div align="center">
  <img src="[GIF-URL-HERE]" alt="Video Walkthrough" width="300" />
</div>

*(Note: Replace placeholder with actual walkthrough GIF link once recorded.)*

## API Choice

- **Chosen API**: Rick and Morty API ([Documentation](https://rickandmortyapi.com/documentation))
- **Endpoint Used**: `https://rickandmortyapi.com/api/character/{id}`
- **Data Retrieved**: Character name (`name`), species (`species`), status (`status`), and avatar image (`image`).

## Notes

Implementing pagination/cycling from ID 1 to 20 using the CodePath AsyncHTTPClient and Picasso for image loading provided a seamless experience for retrieving live JSON data from the Rick and Morty API.

## License

Copyright [2026] [Brandon Vargas]

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
