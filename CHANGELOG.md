# Changelog

## [0.9.5](https://github.com/GenSpectrum/LAPIS/compare/v0.9.4...v0.9.5) (2026-12-17)


### Bug Fixes

* **lapis:** retry when connection to RhyDB was aborted (e.g. due to rolling update) ([#2002](https://github.com/GenSpectrum/LAPIS/issues/2002)) ([bbd8d0a](https://github.com/GenSpectrum/LAPIS/commit/bbd8d0a1f1c4dadca669616925263011885ef512))

## [0.9.4](https://github.com/GenSpectrum/LAPIS/compare/v0.9.3...v0.9.4) (2026-12-17)


### Bug Fixes

* **lapis:** exec java in entrypoint so SIGTERM reaches the JVM ([#1987](https://github.com/GenSpectrum/LAPIS/issues/1987)) ([8fc1b94](https://github.com/GenSpectrum/LAPIS/commit/8fc1b94682bbf50e83cb155500d55e4cdfc60c5c))
* **lapis:** randomize before applying pagination offset ([#2004](https://github.com/GenSpectrum/LAPIS/issues/2004)) ([20d5c4f](https://github.com/GenSpectrum/LAPIS/commit/20d5c4fafa63f776adcdd522102c0d02d3861869))

## [0.9.3](https://github.com/GenSpectrum/LAPIS/compare/v0.9.2...v0.9.3) (2026-11-18)


### Bug Fixes

* **lapis:** `server.tomcat.max-parameter-count=10000` to allow large POST form requests ([#1969](https://github.com/GenSpectrum/LAPIS/issues/1969)) ([fd58465](https://github.com/GenSpectrum/LAPIS/commit/fd5846582ae265dbeb9ae3be8d7e5ce4ce132672)), closes [#1966](https://github.com/GenSpectrum/LAPIS/issues/1966)
* **lapis:** handle range filters with no bounds ([#1971](https://github.com/GenSpectrum/LAPIS/issues/1971)) ([849800f](https://github.com/GenSpectrum/LAPIS/commit/849800f8bcf3bb3e08c7c6c0f8d92f7ade577156))

## [0.9.2](https://github.com/GenSpectrum/LAPIS/compare/v0.9.1...v0.9.2) (2026-11-03)


### Features

* **lapis:** api to compute the count for every lineage including sub lineages ([#1931](https://github.com/GenSpectrum/LAPIS/issues/1931)) ([d8ef6d4](https://github.com/GenSpectrum/LAPIS/commit/d8ef6d4a2377f9079a8460354d41776f1bc80c67))
* **lapis:** make the RhyDB table configurable via rhydb.table ([#1943](https://github.com/GenSpectrum/LAPIS/issues/1943)) ([7029b16](https://github.com/GenSpectrum/LAPIS/commit/7029b165b89e244f7d20e9bad2bca980ad53e3e1))

## [0.9.1](https://github.com/GenSpectrum/LAPIS/compare/v0.9.0...v0.9.1) (2026-10-21)


### Bug Fixes

* **lapis:** `isNull()` advanced queries now also produce `isNull` RhyDB queries ([#1918](https://github.com/GenSpectrum/LAPIS/issues/1918)) ([76beb2d](https://github.com/GenSpectrum/LAPIS/commit/76beb2d62b5456425a328960778f96b44b80e9af))
* **lapis:** handle large arrow strings from RhyDB ([#1919](https://github.com/GenSpectrum/LAPIS/issues/1919)) ([ba73ea3](https://github.com/GenSpectrum/LAPIS/commit/ba73ea31e6b8d98f90a256fb59728f5afcc7ea51))
* **lapis:** render empty Or and And as valid SaneQL ([#1925](https://github.com/GenSpectrum/LAPIS/issues/1925)) ([7b15acb](https://github.com/GenSpectrum/LAPIS/commit/7b15acbc96f43b11e6dcd25a6f7d233950dd13be))

## [0.9.0](https://github.com/GenSpectrum/LAPIS/compare/v0.8.9...v0.9.0) (2026-10-14)


### ⚠ BREAKING CHANGES

* **lapis:** The `/info` (and `/sample/info`) response field `siloVersion` is renamed to `rhydbVersion`. The `/actuator/health` component `silo` is renamed to `rhydb`, with detail keys `rhydbStatus` and `rhydbVersion`.
* **lapis:** deployment args: `--silo.url` is renamed to `--rhydb.url`, and the database-config key `siloClientThreadCount` to `rhydbClientThreadCount`.

### Features

* **lapis-docs:** delete config generator ([#1914](https://github.com/GenSpectrum/LAPIS/issues/1914)) ([012a8c7](https://github.com/GenSpectrum/LAPIS/commit/012a8c742ed42493e3ba5a610a2e963ff2106989))
* **lapis:** rename config silo.url to rhydb.url and siloClientThreadCount to rhydbClientThreadCount ([#1906](https://github.com/GenSpectrum/LAPIS/issues/1906)) ([36226b5](https://github.com/GenSpectrum/LAPIS/commit/36226b5575afa5ed9bb7b5f69d199e44f8f4edcb))
* **lapis:** rename public siloVersion field and silo health component to rhydb ([#1913](https://github.com/GenSpectrum/LAPIS/issues/1913)) ([2b9b0eb](https://github.com/GenSpectrum/LAPIS/commit/2b9b0ebf5f21778ae9b5ab0830dc06e115f57f03))

## [0.8.9](https://github.com/GenSpectrum/LAPIS/compare/v0.8.8...v0.8.9) (2026-10-07)


### Features

* **lapis:** distinguish a SILO timeout from SILO being unreachable ([#1882](https://github.com/GenSpectrum/LAPIS/issues/1882)) ([d8d7595](https://github.com/GenSpectrum/LAPIS/commit/d8d7595eac4955cec44127044db5bd4f6ff576ae))


### Bug Fixes

* **lapis-docs:** rename silo to rhydb in docs ([#1823](https://github.com/GenSpectrum/LAPIS/issues/1823)) ([5369384](https://github.com/GenSpectrum/LAPIS/commit/53693843b1116461ca7719ddd25a683fe630fe7b))
* **lapis:** use RhyDB's renamed SaneQL operators and new default table name ([#1898](https://github.com/GenSpectrum/LAPIS/issues/1898)) ([5ad5551](https://github.com/GenSpectrum/LAPIS/commit/5ad55517d9312434df8b3b30065363e1d9453067))

## [0.8.8](https://github.com/GenSpectrum/LAPIS/compare/v0.8.7...v0.8.8) (2026-09-16)


### Bug Fixes

* **lapis:** only timeout /sample/info calls in SILO health indicator's calls ([#1868](https://github.com/GenSpectrum/LAPIS/issues/1868)) ([04e02bc](https://github.com/GenSpectrum/LAPIS/commit/04e02bc0e6db6b8ebda3a3d1a9c61a46f176cf10))
* **lapis:** set release-please component to lapis to pass commitlint ([#1877](https://github.com/GenSpectrum/LAPIS/issues/1877)) ([24c2ccc](https://github.com/GenSpectrum/LAPIS/commit/24c2cccd34aede428589dabaab70c26f20728fae))

## [0.8.7](https://github.com/GenSpectrum/LAPIS/compare/v0.8.6...v0.8.7) (2026-09-07)


### Bug Fixes

* **lapis:** do not cache aggregations with many group by fields ([#1850](https://github.com/GenSpectrum/LAPIS/issues/1850)) ([2a46e72](https://github.com/GenSpectrum/LAPIS/commit/2a46e72445657eafc00e3e338c584393e359c9fe))
* **lapis:** exit the JVM on OutOfMemoryError ([#1854](https://github.com/GenSpectrum/LAPIS/issues/1854)) ([8724131](https://github.com/GenSpectrum/LAPIS/commit/8724131d3b7d40e6f7187c70270da199004065f5))

## [0.8.6](https://github.com/GenSpectrum/LAPIS/compare/v0.8.5...v0.8.6) (2026-08-19)


### Bug Fixes

* **lapis-docs:** bump astro and @astrojs/starlight in /lapis-docs - fix table formatting ([#1799](https://github.com/GenSpectrum/LAPIS/issues/1799)) ([ec162c5](https://github.com/GenSpectrum/LAPIS/commit/ec162c5ab9a5f1f7277aaaef733c7b59c2022025))

## [0.8.5](https://github.com/GenSpectrum/LAPIS/compare/v0.8.4...v0.8.5) (2026-08-18)


### Features

* **lapis:** support scalar functions in aggregation fields via dot notation ([#1780](https://github.com/GenSpectrum/LAPIS/issues/1780)) ([80a55fd](https://github.com/GenSpectrum/LAPIS/commit/80a55fd5efb5e609c920107d77362b131c918bb4))


### Bug Fixes

* **lapis:** restore `insertion` and `mutation` format in response ([#1798](https://github.com/GenSpectrum/LAPIS/issues/1798)) ([58e1ed6](https://github.com/GenSpectrum/LAPIS/commit/58e1ed6e1b6b64aa84be91976a9311cabc3eb568))

## [0.8.4](https://github.com/GenSpectrum/LAPIS/compare/v0.8.3...v0.8.4) (2026-07-29)


### Features

* **lapis:** add sequence position fields syntax to aggregated endpoint ([#1768](https://github.com/GenSpectrum/LAPIS/issues/1768)) ([bd2c7c8](https://github.com/GenSpectrum/LAPIS/commit/bd2c7c8f84be59ac22030e76e7949ab303475948))
* **lapis:** also handle SILO returning arrow date values ([#1700](https://github.com/GenSpectrum/LAPIS/issues/1700)) ([0d5387c](https://github.com/GenSpectrum/LAPIS/commit/0d5387c9bc507e0fb4b7a208cea43075582e1829))
* **lapis:** send SILO queries as SaneQL ([#1698](https://github.com/GenSpectrum/LAPIS/issues/1698)) ([f561e1c](https://github.com/GenSpectrum/LAPIS/commit/f561e1c4cf0e1e4b0d2c1de265f860d82eb7b6b8))


### Bug Fixes

* **lapis-docs:** resolve TypeScript warnings and add astro check to CI ([#1681](https://github.com/GenSpectrum/LAPIS/issues/1681)) ([5829e17](https://github.com/GenSpectrum/LAPIS/commit/5829e17ea44cdecd99508a860a0334bc8af4dd17))
* **lapis:** send `isNull` to SILO on `isNull(date)` advanced query ([#1697](https://github.com/GenSpectrum/LAPIS/issues/1697)) ([d43345c](https://github.com/GenSpectrum/LAPIS/commit/d43345cdf27ce960b62bf4a71314593494c9b5b7))
* **lapis:** upgrade to Spring boot 4 ([#1719](https://github.com/GenSpectrum/LAPIS/issues/1719)) ([013129f](https://github.com/GenSpectrum/LAPIS/commit/013129fa39ee7d954211de17b560fd08f5ff7f2c))

## [0.8.3](https://github.com/GenSpectrum/LAPIS/compare/v0.8.2...v0.8.3) (2026-04-28)


### Features

* **lapis:** fetch data from SILO in the Apache Arrow format ([#1650](https://github.com/GenSpectrum/LAPIS/issues/1650)) ([6fde912](https://github.com/GenSpectrum/LAPIS/commit/6fde912c8698cc97f8726965392896ad6410f7e9))


### Bug Fixes

* **lapis:** logs in the query parse endpoint ([#1661](https://github.com/GenSpectrum/LAPIS/issues/1661)) ([9313868](https://github.com/GenSpectrum/LAPIS/commit/9313868723ee375ac04481dc52a3a0ddacfcbb9c))

## [0.8.2](https://github.com/GenSpectrum/LAPIS/compare/v0.8.1...v0.8.2) (2026-04-16)


### Bug Fixes

* **lapis:** allow non-ASCII characters in advanced queries ([#1628](https://github.com/GenSpectrum/LAPIS/issues/1628)) ([9cb6949](https://github.com/GenSpectrum/LAPIS/commit/9cb694921292b40b2c191686ebb746a304dda55f))

## [0.8.1](https://github.com/GenSpectrum/LAPIS/compare/v0.8.0...v0.8.1) (2026-04-10)


### Features

* **lapis:** also allow multiple value in int, float and date filters (and concatenate them with `or`) ([#1626](https://github.com/GenSpectrum/LAPIS/issues/1626)) ([7e2736c](https://github.com/GenSpectrum/LAPIS/commit/7e2736c829d305aa0cd121cca6909a68313a40ba))

## [0.8.0](https://github.com/GenSpectrum/LAPIS/compare/v0.7.2...v0.8.0) (2026-03-19)


### ⚠ BREAKING CHANGES

* **lapis:** Backslash is now an escape character inside quoted strings. In regex queries that use `\` as a regex escape, you'll need to pass `\\` now, e.g. before: `division.regex=Basel\{1,2\}` -> after: `division.regex=Basel\\{1,2\\}`

### Features

* **lapis:** support escaping single quotes in advanced query string values ([#1599](https://github.com/GenSpectrum/LAPIS/issues/1599)) ([88d59e9](https://github.com/GenSpectrum/LAPIS/commit/88d59e9c8a0ea8a5b232b0bb651a110d3a665905))


### Bug Fixes

* **lapis:** health check: consider LAPIS "UP" even when SILO is down ([#1594](https://github.com/GenSpectrum/LAPIS/issues/1594)) ([b9abdf9](https://github.com/GenSpectrum/LAPIS/commit/b9abdf951fc8636afe52e78e41a07b91dbb1c2a1))

## [0.7.2](https://github.com/GenSpectrum/LAPIS/compare/v0.7.1...v0.7.2) (2026-03-16)


### Bug Fixes

* **lapis:** set a low timeout on calling SILO info so that the health endpoint doesn't block if SILO doesn't respond ([#1593](https://github.com/GenSpectrum/LAPIS/issues/1593)) ([c501e9d](https://github.com/GenSpectrum/LAPIS/commit/c501e9db1105cff390e03a0ea2b1ba1ea953d89c))

## [0.7.1](https://github.com/GenSpectrum/LAPIS/compare/v0.7.0...v0.7.1) (2026-03-10)


### Features

* **lapis:** `/query/parse` endpoint: add optional parameter  `doFullValidation` to make sure that the query will execute successfully ([#1581](https://github.com/GenSpectrum/LAPIS/issues/1581)) ([2db897d](https://github.com/GenSpectrum/LAPIS/commit/2db897dab5789ef44928a34a409fc13269b342f8))

## [0.7.0](https://github.com/GenSpectrum/LAPIS/compare/v0.6.8...v0.7.0) (2026-03-09)


### ⚠ BREAKING CHANGES

* **lapis:** Before: `?region=` would match null regions. After: `?region.isNull=true` matches null regions, `?region=` matches empty string regions. Empty strings are treated as such, before `intFrom=` would filter for unbounded `int`.

### Features

* **lapis:** add explicit `xxx.isNull` filters that let users filter for `null` or non-`null`, don't treat `""` as `null` in filters anymore ([#1574](https://github.com/GenSpectrum/LAPIS/issues/1574)) ([68eb461](https://github.com/GenSpectrum/LAPIS/commit/68eb4615f107f135c1ffcfbafc1f3bc656040262))


### Bug Fixes

* **lapis:** remove unnecessary field `valuesAreUnique` from database config ([#1577](https://github.com/GenSpectrum/LAPIS/issues/1577)) ([2067441](https://github.com/GenSpectrum/LAPIS/commit/2067441841c4469eb68f00d40757aa4863d1bc35)), closes [#1573](https://github.com/GenSpectrum/LAPIS/issues/1573)

## [0.6.8](https://github.com/GenSpectrum/LAPIS/compare/v0.6.7...v0.6.8) (2026-03-05)


### Bug Fixes

* **lapis:** reliably serve whole llms.txt - only flush the response when it did compress ([#1576](https://github.com/GenSpectrum/LAPIS/issues/1576)) ([5745897](https://github.com/GenSpectrum/LAPIS/commit/574589716cc48cdf18420aaba9cbf57734357992))

## [0.6.7](https://github.com/GenSpectrum/LAPIS/compare/v0.6.6...v0.6.7) (2026-03-03)


### Features

* **lapis-e2e:** add more testing for advanced variant queries ([#1558](https://github.com/GenSpectrum/LAPIS/issues/1558)) ([192b634](https://github.com/GenSpectrum/LAPIS/commit/192b634b8e0f0a56410ddba81cbda3afd6ad6250))
* **lapis:** add `llms.txt` - instructions for LLM agents that use a LAPIS instance ([#1553](https://github.com/GenSpectrum/LAPIS/issues/1553)) ([ef6494c](https://github.com/GenSpectrum/LAPIS/commit/ef6494c4e25e278292b3608a3efc5a7670c34eb3))


### Bug Fixes

* **lapis:** advanced queries: allow ambiguous mutation symbols in "mutation from", disallow `.` and `-` in insertions ([#1549](https://github.com/GenSpectrum/LAPIS/issues/1549)) ([244a289](https://github.com/GenSpectrum/LAPIS/commit/244a28993dbd185be94f522ea4e11d404fb64147))

## [0.6.6](https://github.com/GenSpectrum/LAPIS/compare/v0.6.5...v0.6.6) (2026-02-18)


### Features

* new query parse endpoint ([#1531](https://github.com/GenSpectrum/LAPIS/issues/1531)) ([03cdd6a](https://github.com/GenSpectrum/LAPIS/commit/03cdd6a519242be6ccf61ed45a114493351cf09b))

## [0.6.5](https://github.com/GenSpectrum/LAPIS/compare/v0.6.4...v0.6.5) (2026-02-17)


### Features

* **lapis:** make it possible to protect a LAPIS instance by OAuth to require user login before accessing the data ([#1521](https://github.com/GenSpectrum/LAPIS/issues/1521)) ([5f9d764](https://github.com/GenSpectrum/LAPIS/commit/5f9d76414ae1f34d29fc0bf177ca2b582a240067)), closes [#251](https://github.com/GenSpectrum/LAPIS/issues/251)
* **lapis:** support `filename*` with UTF-8 character encoding ([#1532](https://github.com/GenSpectrum/LAPIS/issues/1532)) ([b375e8a](https://github.com/GenSpectrum/LAPIS/commit/b375e8ae39f95da310d059dcc615b765755d99e0))


### Bug Fixes

* **lapis:** throw 'bad request' error when queries are malformed ([#1534](https://github.com/GenSpectrum/LAPIS/issues/1534)) ([786a6ca](https://github.com/GenSpectrum/LAPIS/commit/786a6caab6b383b21a3c32743f7e932bbf653034))

## [0.6.4](https://github.com/GenSpectrum/LAPIS/compare/v0.6.3...v0.6.4) (2026-01-14)


### Features

* **lapis:** add new endpoint `/component/queriesOverTime` ([#1496](https://github.com/GenSpectrum/LAPIS/issues/1496)) ([6a9597c](https://github.com/GenSpectrum/LAPIS/commit/6a9597cda9a114568e020336ad6549abef9b3c2d))
* **lapis:** remove `protected` OpennessLevel ([#1499](https://github.com/GenSpectrum/LAPIS/issues/1499)) ([f1d24c5](https://github.com/GenSpectrum/LAPIS/commit/f1d24c585a45c5c45013bc9dd231e1b0e0ded244))

## [0.6.3](https://github.com/GenSpectrum/LAPIS/compare/v0.6.2...v0.6.3) (2025-12-09)


### Features

* **lapis-docs:** give examples for boolean queries ([#1470](https://github.com/GenSpectrum/LAPIS/issues/1470)) ([d211119](https://github.com/GenSpectrum/LAPIS/commit/d2111196232166329093b688ec6f65569087e083))
* **lapis-docs:** improve advanced queries docs ([#1468](https://github.com/GenSpectrum/LAPIS/issues/1468)) ([6df0ed0](https://github.com/GenSpectrum/LAPIS/commit/6df0ed0e39e8c2dac143cf5078bd856a9d5cf41e))
* **lapis-docs:** mention n-of syntax earlier ([#1471](https://github.com/GenSpectrum/LAPIS/issues/1471)) ([d327c74](https://github.com/GenSpectrum/LAPIS/commit/d327c7494b51e8ecdcdbb5e2b7639bbde8e4456b))


### Bug Fixes

* **lapis:** always return a data version ([#1467](https://github.com/GenSpectrum/LAPIS/issues/1467)) ([57e1cfa](https://github.com/GenSpectrum/LAPIS/commit/57e1cfa21cbe5374eaef365eeabb55ef90b5164b))

## [0.6.2](https://github.com/GenSpectrum/LAPIS/compare/v0.6.1...v0.6.2) (2025-12-02)


### Features

* **lapis:** automate access key rotation ([#1429](https://github.com/GenSpectrum/LAPIS/issues/1429)) ([edbcfa7](https://github.com/GenSpectrum/LAPIS/commit/edbcfa7dcbcf0371d7d436edd84ec0dff6cca768))
* **lapis:** for protected data, require &gt;= 10 sequences per request ([#1428](https://github.com/GenSpectrum/LAPIS/issues/1428)) ([4f4c429](https://github.com/GenSpectrum/LAPIS/commit/4f4c42941fb14aca10146babfea39c9f6543a898))
* **lapis:** support random with seed ([#1426](https://github.com/GenSpectrum/LAPIS/issues/1426)) ([0773dcd](https://github.com/GenSpectrum/LAPIS/commit/0773dcdbe3dafbc1c7b13df4fb0480279a00e442))


### Bug Fixes

* **lapis-e2e:** fix invalid insertion indices ([#1421](https://github.com/GenSpectrum/LAPIS/issues/1421)) ([53f2dab](https://github.com/GenSpectrum/LAPIS/commit/53f2dab2529fbed05a1a26c7560914c69b7bf606))
* **lapis:** also regard request parameters for non-GET requests ([#1427](https://github.com/GenSpectrum/LAPIS/issues/1427)) ([4c8cf32](https://github.com/GenSpectrum/LAPIS/commit/4c8cf328359b3e97487623af107609bb93cd2cf2))

## [0.6.1](https://github.com/GenSpectrum/LAPIS/compare/v0.6.0...v0.6.1) (2025-10-14)


### Bug Fixes

* **lapis:** close connection to SILO if client cancels request to LAPIS ([#1393](https://github.com/GenSpectrum/LAPIS/issues/1393)) ([17012a8](https://github.com/GenSpectrum/LAPIS/commit/17012a8897512532b3f950c474b34fd872a8e0c7))

## [0.6.0](https://github.com/GenSpectrum/LAPIS/compare/v0.5.18...v0.6.0) (2025-10-07)


### ⚠ BREAKING CHANGES

* **lapis:** make `generateLineageIndex` in the database config a string field

### Features

* **lapis:** make `generateLineageIndex` in the database config a string field ([#1377](https://github.com/GenSpectrum/LAPIS/issues/1377)) ([3f02855](https://github.com/GenSpectrum/LAPIS/commit/3f0285593a5356c647a541b92668fe84bcfa0cd2))


## [0.5.20](https://github.com/GenSpectrum/LAPIS/compare/v0.5.19...v0.5.20) (2025-11-12)

### Features

* **lapis:** for protected data, require &gt;= 10 sequences per request ([97e651c](https://github.com/GenSpectrum/LAPIS/commit/97e651cc32c3ceb9579b8b748fa598d209762b96))
* **lapis:** automate access key rotation ([2abed81](https://github.com/GenSpectrum/LAPIS/commit/2abed81c66d24fb690679160be588a750ac9c224))

### Bug Fixes

* **lapis:** also regard request parameters for non-GET requests ([aff7eb5](https://github.com/GenSpectrum/LAPIS/commit/aff7eb5ef3bc48f3b79db3ac2f7eefb1f7607327))


## [0.5.19](https://github.com/GenSpectrum/LAPIS/compare/v.0.5.18...v0.5.19) (2025-10-15)


### Features
Backported bug fix of commit described below available as docker image tag [v0.5.19](https://github.com/GenSpectrum/LAPIS/pkgs/container/lapis/544882049?tag=v0.5.19)


### Bug Fixes

* **lapis:** close connection to SILO if client cancels request to LAPIS ([#1393](https://github.com/GenSpectrum/LAPIS/issues/1393)) ([17012a8](https://github.com/GenSpectrum/LAPIS/commit/050d04a5f1abf5cf7f234106d3e5fba00f758632))

## [0.5.18](https://github.com/GenSpectrum/LAPIS/compare/v0.5.17...v0.5.18) (2025-10-01)


### Bug Fixes

* **lapis:** also don't log the stack trace when SILO says that it's not available yet ([#1376](https://github.com/GenSpectrum/LAPIS/issues/1376)) ([b4ee14d](https://github.com/GenSpectrum/LAPIS/commit/b4ee14d752c0d0342fd866ac402de585df51d9a4))
* **lapis:** don't spam the log with stack traces when SILO can't be reached ([#1373](https://github.com/GenSpectrum/LAPIS/issues/1373)) ([0e35d0f](https://github.com/GenSpectrum/LAPIS/commit/0e35d0f2c0dd72058be71b050e97ec710536e9eb))

## [0.5.17](https://github.com/GenSpectrum/LAPIS/compare/v0.5.16...v0.5.17) (2025-09-15)


### Bug Fixes

* **lapis:** fix 500 server error in *mutationsOverTime endpoints ([#1357](https://github.com/GenSpectrum/LAPIS/issues/1357)) ([d056d6c](https://github.com/GenSpectrum/LAPIS/commit/d056d6cc075a15c72bd77b3d9991cefe6baf7139))

## [0.5.16](https://github.com/GenSpectrum/LAPIS/compare/v0.5.15...v0.5.16) (2025-09-03)


### Features

* **lapis:** make thread count for SILO client configurable ([#1352](https://github.com/GenSpectrum/LAPIS/issues/1352)) ([d541fb8](https://github.com/GenSpectrum/LAPIS/commit/d541fb8a6018cbaf4d6d47b3fae7a45dfbe939bf))
* **lapis:** mutationsOverTime endpoint: return total sequence count per dateRange ([#1316](https://github.com/GenSpectrum/LAPIS/issues/1316)) ([b29c921](https://github.com/GenSpectrum/LAPIS/commit/b29c9214cd247211e329fb32e82c0889d6fc4d81))

## [0.5.15](https://github.com/GenSpectrum/LAPIS/compare/v0.5.14...v0.5.15) (2025-08-21)


### Features

* **lapis:** add example value to /phyloSubtree endpoints docs ([#1337](https://github.com/GenSpectrum/LAPIS/issues/1337)) ([21e659e](https://github.com/GenSpectrum/LAPIS/commit/21e659ecfd8ffe76cb4a415f04c74bb5357bbe14))


### Bug Fixes

* **lapis:** fix response schema of /phyloSubtree in OpenAPI spec ([#1336](https://github.com/GenSpectrum/LAPIS/issues/1336)) ([c3c3e75](https://github.com/GenSpectrum/LAPIS/commit/c3c3e75d73a8f3ddec153f62650d529f0ee82ca4))
* **lapis:** increase maximum string length in JSON parser ([#1332](https://github.com/GenSpectrum/LAPIS/issues/1332)) ([1765428](https://github.com/GenSpectrum/LAPIS/commit/17654285b0b29347fcb89a7c43ebeb42f2b87c25))
* **lapis:** truncate error details if they are too long ([#1334](https://github.com/GenSpectrum/LAPIS/issues/1334)) ([b51157d](https://github.com/GenSpectrum/LAPIS/commit/b51157d466eca6b9d1a57a8082763e91eb9e63c4))

## [0.5.14](https://github.com/GenSpectrum/LAPIS/compare/v0.5.13...v0.5.14) (2025-08-19)


### Features

* **lapis:** ensure order preservation for muts and dateRanges in mutationsOverTime ([#1317](https://github.com/GenSpectrum/LAPIS/issues/1317)) ([8d2c731](https://github.com/GenSpectrum/LAPIS/commit/8d2c73158df5a45856385196168e0500ec99d067))


### Bug Fixes

* **lapis:** prevent errors for mutationsOverTime endpoint and potentially other endpoints ([#1322](https://github.com/GenSpectrum/LAPIS/issues/1322)) ([bed930b](https://github.com/GenSpectrum/LAPIS/commit/bed930b7bfeecb85c83b55c5d7c3ad6ea1bdcd57))

## [0.5.13](https://github.com/GenSpectrum/LAPIS/compare/v0.5.12...v0.5.13) (2025-08-17)


### Features

* **lapis:** add phylo tree queries to variant filters ([#1311](https://github.com/GenSpectrum/LAPIS/issues/1311)) ([26e3096](https://github.com/GenSpectrum/LAPIS/commit/26e30965d4b616524bef68d8aa89f2c51973e862))

## [0.5.12](https://github.com/GenSpectrum/LAPIS/compare/v0.5.11...v0.5.12) (2025-08-11)


### Features

* **lapis:** add phyloSubtree endpoint ([#1293](https://github.com/GenSpectrum/LAPIS/issues/1293)) ([af5f2a3](https://github.com/GenSpectrum/LAPIS/commit/af5f2a383f7d5266575ba32cca578328d625d5db))

## [0.5.11](https://github.com/GenSpectrum/LAPIS/compare/v0.5.10...v0.5.11) (2025-08-06)


### Features

* **lapis:** support TSV with escaped special characters ([#1295](https://github.com/GenSpectrum/LAPIS/issues/1295)) ([d2599f2](https://github.com/GenSpectrum/LAPIS/commit/d2599f2894cd5eab0ac902c4fdcc904597cebb77))

## [0.5.10](https://github.com/GenSpectrum/LAPIS/compare/v0.5.9...v0.5.10) (2025-08-06)


### Bug Fixes

* **lapis:** mutations over time need only aggregatedDataAccessKey ([#1303](https://github.com/GenSpectrum/LAPIS/issues/1303)) ([baadcee](https://github.com/GenSpectrum/LAPIS/commit/baadcee651d7aa9cbbedfccaace654c12c2ec4f7))

## [0.5.9](https://github.com/GenSpectrum/LAPIS/compare/v0.5.8...v0.5.9) (2025-07-29)


### Features

* **lapis:** add mostRecentCommonAncestor endpoint ([#1277](https://github.com/GenSpectrum/LAPIS/issues/1277)) ([e062ebc](https://github.com/GenSpectrum/LAPIS/commit/e062ebccec6f7488a8500d81916111a395067f75))
* **lapis:** add PhyloDescendantOf filter option ([#1284](https://github.com/GenSpectrum/LAPIS/issues/1284)) ([d5681e0](https://github.com/GenSpectrum/LAPIS/commit/d5681e08808807bb713d11f25bc4916f49b5972a))
* **lapis:** rename `phyloTreeNodeIdentifier` as `isPhyloTreeField` ([#1291](https://github.com/GenSpectrum/LAPIS/issues/1291)) ([ea4b5ba](https://github.com/GenSpectrum/LAPIS/commit/ea4b5baaf31e910501929424c2aa2b86f07301fb))

## [0.5.8](https://github.com/GenSpectrum/LAPIS/compare/v0.5.7...v0.5.8) (2025-07-21)


### Features

* **lapis:** add aminoAcidMutationsOverTime ([#1270](https://github.com/GenSpectrum/LAPIS/issues/1270)) ([c9adf26](https://github.com/GenSpectrum/LAPIS/commit/c9adf264268cbbdf291ff4b84649e3a114012868)), closes [#1214](https://github.com/GenSpectrum/LAPIS/issues/1214)

## [0.5.7](https://github.com/GenSpectrum/LAPIS/compare/v0.5.6...v0.5.7) (2025-07-18)


### Features

* **lapis:** add parameter `fastaHeaderTemplate` to customize the fasta header in sequences endpoints ([#1258](https://github.com/GenSpectrum/LAPIS/issues/1258)) ([ac7fc29](https://github.com/GenSpectrum/LAPIS/commit/ac7fc29bb3d7eb8f76a2b12f6661cf89cf7fad37)), closes [#857](https://github.com/GenSpectrum/LAPIS/issues/857)
* **lapis:** drop sorting by segment/gene from docs of sequence endpoints ([#1268](https://github.com/GenSpectrum/LAPIS/issues/1268)) ([bc67a7c](https://github.com/GenSpectrum/LAPIS/commit/bc67a7c109e129744f1da932375fd6671fab9cdf)), closes [#1248](https://github.com/GenSpectrum/LAPIS/issues/1248)

## [0.5.6](https://github.com/GenSpectrum/LAPIS/compare/v0.5.5...v0.5.6) (2025-07-15)


### Features

* **lapis:** add nucleotideMutationsOverTime endpoint ([#1229](https://github.com/GenSpectrum/LAPIS/issues/1229)) ([cade8d9](https://github.com/GenSpectrum/LAPIS/commit/cade8d9a1ec217c3d449c882b77a1ac07574a7bb)), closes [#1205](https://github.com/GenSpectrum/LAPIS/issues/1205)

## [0.5.5](https://github.com/GenSpectrum/LAPIS/compare/v0.5.4...v0.5.5) (2025-07-01)


### Bug Fixes

* **lapis:** also return sequences that are null when requesting JSON or NDJSON ([#1256](https://github.com/GenSpectrum/LAPIS/issues/1256)) ([a888965](https://github.com/GenSpectrum/LAPIS/commit/a888965c000abafd80cebeb5a88861ab2a93dd8e)), closes [#1255](https://github.com/GenSpectrum/LAPIS/issues/1255)

## [0.5.4](https://github.com/GenSpectrum/LAPIS/compare/v0.5.3...v0.5.4) (2025-07-01)


### Features

* **lapis:** adapt to SILO changes that renamed the unaligned sequences to have the "unaligned_" prefix ([#1225](https://github.com/GenSpectrum/LAPIS/issues/1225)) ([d669335](https://github.com/GenSpectrum/LAPIS/commit/d6693359a987708e932b1aefb8e4e5ca82e1cce9))
* **lapis:** add endpoint `/sample/alignedAminoAcidSequences` to download all genes at once ([#1242](https://github.com/GenSpectrum/LAPIS/issues/1242)) ([36dfd5f](https://github.com/GenSpectrum/LAPIS/commit/36dfd5fe16998721b681859ed8c990d49cb788ed))
* **lapis:** add endpoint `/sample/unalignedNucleotideSequences` for multi-segmented organism to download several sequences at once ([#1246](https://github.com/GenSpectrum/LAPIS/issues/1246)) ([f9275c2](https://github.com/GenSpectrum/LAPIS/commit/f9275c2875b19b74f654a0018cbef1faa66e2182))
* **lapis:** add endpoint to download all aligned segments (or a subset) at once (for multi segmented organisms) ([#1235](https://github.com/GenSpectrum/LAPIS/issues/1235)) ([6207d32](https://github.com/GenSpectrum/LAPIS/commit/6207d32bf736eb4b4689916b7eb2c661327363b5))

## [0.5.3](https://github.com/GenSpectrum/LAPIS/compare/v0.5.2...v0.5.3) (2025-06-05)


### Bug Fixes

* **lapis:** fix Swagger UI layout of GET requests ([#1217](https://github.com/GenSpectrum/LAPIS/issues/1217)) ([70b0089](https://github.com/GenSpectrum/LAPIS/commit/70b0089c896eda559b5fe5404b4c741715fa30b0)), closes [#1193](https://github.com/GenSpectrum/LAPIS/issues/1193)

## [0.5.2](https://github.com/GenSpectrum/LAPIS/compare/v0.5.1...v0.5.2) (2025-06-03)


### Bug Fixes

* **lapis:** advanced queries: tell which metadata fields exist when finding an unknown one ([#1209](https://github.com/GenSpectrum/LAPIS/issues/1209)) ([1011154](https://github.com/GenSpectrum/LAPIS/commit/1011154db50b541b166f88d996f966fdb45c8293))
* **lapis:** allow advanced queries to be used with simple variant and metadata queries ([#1212](https://github.com/GenSpectrum/LAPIS/issues/1212)) ([8a1409e](https://github.com/GenSpectrum/LAPIS/commit/8a1409e736abbdcf3d9b2e3e136ca04789717ad2))

## [0.5.1](https://github.com/GenSpectrum/LAPIS/compare/v0.5.0...v0.5.1) (2025-05-28)


### Bug Fixes

* **lapis:** advanced queries: make `.regex` case-insensitive ([#1198](https://github.com/GenSpectrum/LAPIS/issues/1198)) ([fd85fa5](https://github.com/GenSpectrum/LAPIS/commit/fd85fa5fbe8cb765c6a994214d10fb587cd36d10))

## [0.5.0](https://github.com/GenSpectrum/LAPIS/compare/v0.4.5...v0.5.0) (2025-05-22)


### ⚠ BREAKING CHANGES

* **lapis:** lapisAllowsRegexSearch on string metadata fields in the database config is not necessary anymore, regex search is always enabled for all string fields.

### Features

* **lapis:** add advanced queries feature ([#1144](https://github.com/GenSpectrum/LAPIS/issues/1144)) ([b8e8ca8](https://github.com/GenSpectrum/LAPIS/commit/b8e8ca8177e987e1dce4c4c7d0fcf298cfe02574))

## [0.4.5](https://github.com/GenSpectrum/LAPIS/compare/v0.4.4...v0.4.5) (2025-05-15)




### Bug Fixes

* **lapis-docs:** correct invalid gene in example ([#1165](https://github.com/GenSpectrum/LAPIS/issues/1165)) ([42b79a2](https://github.com/GenSpectrum/LAPIS/commit/42b79a2548e0a68027e871d2bde03d60e7f790f0))
* **lapis-docs:** fix condition when to show the "variant queries are not available" banner ([#1186](https://github.com/GenSpectrum/LAPIS/issues/1186)) ([6fe60fe](https://github.com/GenSpectrum/LAPIS/commit/6fe60fe9f7bcb943d5d5e35cb8448ddebe93e1f5))

## [0.4.4](https://github.com/GenSpectrum/LAPIS/compare/v0.4.3...v0.4.4) (2025-04-22)


### Bug Fixes

* **lapis:** add missing `dataFormat` to amino acid mutation GET endpoint in Swagger UI ([#1160](https://github.com/GenSpectrum/LAPIS/issues/1160)) ([5c4dbe2](https://github.com/GenSpectrum/LAPIS/commit/5c4dbe2f58082522ca4f321c20bf0f6e2cce1849)), closes [#1159](https://github.com/GenSpectrum/LAPIS/issues/1159)

## [0.4.3](https://github.com/GenSpectrum/LAPIS/compare/v0.4.2...v0.4.3) (2025-04-15)


### Features

* **lapis:** add `fields` property to mutation endpoints ([#1149](https://github.com/GenSpectrum/LAPIS/issues/1149)) ([4d8df3a](https://github.com/GenSpectrum/LAPIS/commit/4d8df3a937fe9b66ec9d77e3ac4f4b75446c694d)), closes [#1092](https://github.com/GenSpectrum/LAPIS/issues/1092)

## [0.4.2](https://github.com/GenSpectrum/LAPIS/compare/v0.4.1...v0.4.2) (2025-03-31)


### Features

* **lapis:** return empty lineage definitions when SILO returns an empty file ([#1126](https://github.com/GenSpectrum/LAPIS/issues/1126)) ([64651ad](https://github.com/GenSpectrum/LAPIS/commit/64651aded37b441de7e90cf614671f0d5c1e9823))


### Bug Fixes

* **lapis-docs:** mention how arrays must be supplied in form urlencoded requests ([#1128](https://github.com/GenSpectrum/LAPIS/issues/1128)) ([4f24a76](https://github.com/GenSpectrum/LAPIS/commit/4f24a763e1ec2168a0f034276261c31e9eb48bfe)), closes [#1089](https://github.com/GenSpectrum/LAPIS/issues/1089)
* **lapis:** also return CSV header when there are no data ([#1138](https://github.com/GenSpectrum/LAPIS/issues/1138)) ([aba1320](https://github.com/GenSpectrum/LAPIS/commit/aba1320e740e28581420750125ec2299bf3d9948)), closes [#1090](https://github.com/GenSpectrum/LAPIS/issues/1090)

## [0.4.1](https://github.com/GenSpectrum/LAPIS/compare/v0.4.0...v0.4.1) (2025-03-21)


### Bug Fixes

* **lapis-docs:** allow all hosts ([#1129](https://github.com/GenSpectrum/LAPIS/issues/1129)) ([d0ea4e2](https://github.com/GenSpectrum/LAPIS/commit/d0ea4e2bb14239ed5209d28bb9f7c77a3e920264)), closes [#1124](https://github.com/GenSpectrum/LAPIS/issues/1124)

## [0.4.0](https://github.com/GenSpectrum/LAPIS/compare/v0.3.17...v0.4.0) (2025-03-21)


### ⚠ BREAKING CHANGES

* **lapis:** No longer support .* wildcard in advanced queries. Use ? syntax instead.

### Bug Fixes

* **lapis:** pass correctly escaped stop codon to SILO ([be1bb87](https://github.com/GenSpectrum/LAPIS/commit/be1bb873aa0358f4d74eb69be3e08c913d445302)), closes [#1105](https://github.com/GenSpectrum/LAPIS/issues/1105)

## [0.3.17](https://github.com/GenSpectrum/LAPIS/compare/v0.3.16...v0.3.17) (2025-03-17)


### Bug Fixes

* **lapis:** return proper error message when lineage definition from SILO is invalid YAML ([#1117](https://github.com/GenSpectrum/LAPIS/issues/1117)) ([cdf9b63](https://github.com/GenSpectrum/LAPIS/commit/cdf9b6342fce6647518d57f1c2a3021070465d0e)), closes [#1104](https://github.com/GenSpectrum/LAPIS/issues/1104)

## [0.3.16](https://github.com/GenSpectrum/LAPIS/compare/v0.3.15...v0.3.16) (2025-03-11)


### Bug Fixes

* **lapis:** only keep old log files for 30 days ([#1111](https://github.com/GenSpectrum/LAPIS/issues/1111)) ([66952c5](https://github.com/GenSpectrum/LAPIS/commit/66952c573b218cb47e98246708ccbeb1c7618681))

## [0.3.15](https://github.com/GenSpectrum/LAPIS/compare/v0.3.14...v0.3.15) (2025-03-03)


### Features

* **lapis:** pass through `coverage` from SILO in mutation endpoints ([#1094](https://github.com/GenSpectrum/LAPIS/issues/1094)) ([ed90514](https://github.com/GenSpectrum/LAPIS/commit/ed9051476990ccde16c50a94cba1327f04186282)), closes [#1091](https://github.com/GenSpectrum/LAPIS/issues/1091)


### Bug Fixes

* **lapis:** reject unknown data formats ([#1093](https://github.com/GenSpectrum/LAPIS/issues/1093)) ([b1cc7fd](https://github.com/GenSpectrum/LAPIS/commit/b1cc7fdbe4244c79736223e2620d3a810bfc6c76)), closes [#1078](https://github.com/GenSpectrum/LAPIS/issues/1078)

## [0.3.14](https://github.com/GenSpectrum/LAPIS/compare/v0.3.13...v0.3.14) (2025-02-10)


### Features

* **lapis:** expose the lineage definition files used by SILO ([#1073](https://github.com/GenSpectrum/LAPIS/issues/1073)) ([2ac977c](https://github.com/GenSpectrum/LAPIS/commit/2ac977ceab23a6479a343bcee2234c289f88fd4f)), closes [#1034](https://github.com/GenSpectrum/LAPIS/issues/1034)

## [0.3.13](https://github.com/GenSpectrum/LAPIS/compare/v0.3.12...v0.3.13) (2025-01-31)


### Features

* **lapis:** add `siloVersion` to response info ([#1066](https://github.com/GenSpectrum/LAPIS/issues/1066)) ([c1edcf3](https://github.com/GenSpectrum/LAPIS/commit/c1edcf3867d9744920c82ac20c07b55b79b88e06))

## [0.3.12](https://github.com/GenSpectrum/LAPIS/compare/v0.3.11...v0.3.12) (2025-01-22)


### Bug Fixes

* **lapis:** don't show the single segmented sequence download when there are no nucleotide sequences ([#1054](https://github.com/GenSpectrum/LAPIS/issues/1054)) ([f27f94b](https://github.com/GenSpectrum/LAPIS/commit/f27f94b6fee8ea79e5feee076394e8a171db977b))

## [0.3.11](https://github.com/GenSpectrum/LAPIS/compare/v0.3.10...v0.3.11) (2025-01-17)


### Features

* **lapis:** stream JSON responses ([#1053](https://github.com/GenSpectrum/LAPIS/issues/1053)) ([bfb5f99](https://github.com/GenSpectrum/LAPIS/commit/bfb5f994c6e0adfeb4380f436a12d4179039974a)), closes [#1047](https://github.com/GenSpectrum/LAPIS/issues/1047)


### Bug Fixes

* **lapis:** fix description of mutation objects in OpenApi spec ([#1051](https://github.com/GenSpectrum/LAPIS/issues/1051)) ([c6f625e](https://github.com/GenSpectrum/LAPIS/commit/c6f625e22074731e12f6cdbcb68344350e65503e))

## [0.3.10](https://github.com/GenSpectrum/LAPIS/compare/v0.3.9...v0.3.10) (2024-12-03)


### Features

* **lapis:** add LAPIS version to info response ([#1019](https://github.com/GenSpectrum/LAPIS/issues/1019)) ([7d8d713](https://github.com/GenSpectrum/LAPIS/commit/7d8d7132150896b85244dbd240b15005b2aa47ec))

## [0.3.9](https://github.com/GenSpectrum/LAPIS/compare/v0.3.8...v0.3.9) (2024-11-14)


### Features

* **lapis-docs:** mark sections of the docs that are generated from the config ([b2009eb](https://github.com/GenSpectrum/LAPIS/commit/b2009eb4674fe1f9d790a5f64e80d4c7f0bb2808)), closes [#928](https://github.com/GenSpectrum/LAPIS/issues/928)

## [0.3.8](https://github.com/GenSpectrum/LAPIS/compare/v0.3.7...v0.3.8) (2024-10-23)


### Bug Fixes

* **lapis:** get rid of logger config deprecation warnings in the log ([e7c3908](https://github.com/GenSpectrum/LAPIS/commit/e7c39082c4ac34e5ce086584b17427df6a5d6ee8)), closes [#972](https://github.com/GenSpectrum/LAPIS/issues/972)

## [0.3.7](https://github.com/GenSpectrum/LAPIS/compare/v0.3.6...v0.3.7) (2024-10-21)


### Features

* **lapis:** adapt to new generalized lineage system ([508bc8e](https://github.com/GenSpectrum/LAPIS/commit/508bc8ec52579724f33d50767b6bcd8d47264f0d)), closes [#961](https://github.com/GenSpectrum/LAPIS/issues/961)

## [0.3.6](https://github.com/GenSpectrum/LAPIS/compare/v0.3.5...v0.3.6) (2024-10-15)


### Features

* **lapis:** make it possible to fetch sequences in JSON and NDJSON format ([ba18956](https://github.com/GenSpectrum/LAPIS/commit/ba189565d7c40ea5b0c43e4f11a8a64b688f5de4)), closes [#971](https://github.com/GenSpectrum/LAPIS/issues/971)

## [0.3.5](https://github.com/GenSpectrum/LAPIS/compare/v0.3.4...v0.3.5) (2024-10-10)


### Features

* **lapis:** validate that `lapisAllowsRegexSearch`-fields are of type string ([97b3ce9](https://github.com/GenSpectrum/LAPIS/commit/97b3ce912c7b28304aec823fd6c794c9d9a99525))
* **lapis:** validate that metadata fields do not contain the reserved character `.` ([97b3ce9](https://github.com/GenSpectrum/LAPIS/commit/97b3ce912c7b28304aec823fd6c794c9d9a99525)), closes [#976](https://github.com/GenSpectrum/LAPIS/issues/976)

## [0.3.4](https://github.com/GenSpectrum/LAPIS/compare/v0.3.3...v0.3.4) (2024-10-02)


### Features

* **lapis:** order CSV/TSV columns of aggregated/details data as specified in the request fields or as in the database config ([6cf8704](https://github.com/GenSpectrum/LAPIS/commit/6cf8704e61c9435b37e3846d210496bcad00a977)), closes [#910](https://github.com/GenSpectrum/LAPIS/issues/910)


### Bug Fixes

* **lapis-docs:** fix link on landing page ([d4137b3](https://github.com/GenSpectrum/LAPIS/commit/d4137b3e3de8daf6a9001f1beaff17ef7d9b53df))

## [0.3.3](https://github.com/GenSpectrum/LAPIS/compare/v0.3.2...v0.3.3) (2024-09-25)


### Features

* **lapis:** abort on startup when silo url has invalid syntax ([373d662](https://github.com/GenSpectrum/LAPIS/commit/373d6625abfb74c46b0ec65f020126c7c87089c4)), closes [#939](https://github.com/GenSpectrum/LAPIS/issues/939)


### Bug Fixes

* **lapis-docs:** Sequence file naming scheme uses indexes now not names ([1e7cd60](https://github.com/GenSpectrum/LAPIS/commit/1e7cd604a3c9ecbd8c5d21e0fa07903ad1aebbe9))

## [0.3.2](https://github.com/GenSpectrum/LAPIS/compare/v0.3.1...v0.3.2) (2024-09-10)


### Features

* **lapis:** add healthcheck to Docker containers ([0944990](https://github.com/GenSpectrum/LAPIS/commit/0944990e1aa97e47bfee43d8356571b23b190c58)), closes [#813](https://github.com/GenSpectrum/LAPIS/issues/813)
* **lapis:** add instance name to landing page json ([6c5f81b](https://github.com/GenSpectrum/LAPIS/commit/6c5f81b1eb445f15813d2166c195331effd5495e))

## [0.3.1](https://github.com/GenSpectrum/LAPIS/compare/v0.3.0...v0.3.1) (2024-08-26)


### Features

* **lapis:** omit sequences with `null` values in unaligned fasta downloads ([f1931a6](https://github.com/GenSpectrum/LAPIS/commit/f1931a686d0046e88016b18c90adb3502ea1575f)), closes [#912](https://github.com/GenSpectrum/LAPIS/issues/912)

## [0.3.0](https://github.com/GenSpectrum/LAPIS/compare/v0.2.11...v0.3.0) (2024-08-26)


### ⚠ BREAKING CHANGES

* **lapis:** use dot symbol as string search regex separator

### Features

* **lapis:** use dot symbol as regex separator [#908](https://github.com/GenSpectrum/LAPIS/issues/908) ([3728c7e](https://github.com/GenSpectrum/LAPIS/commit/3728c7efccdc06a36915e563490d9a5e9c2345e0))

## [0.2.11](https://github.com/GenSpectrum/LAPIS/compare/v0.2.10...v0.2.11) (2024-08-22)


### Features

* **lapis-docs:** document string search feature ([ae098a9](https://github.com/GenSpectrum/LAPIS/commit/ae098a91692ecafb1c96d8a2a10b0c197475f36b))
* **lapis:** hint to which regex syntax is used in Swagger docs ([ca4fcdc](https://github.com/GenSpectrum/LAPIS/commit/ca4fcdc7550240bd448a8a3960c5e206096bd80f)), closes [#903](https://github.com/GenSpectrum/LAPIS/issues/903)

## [0.2.10](https://github.com/GenSpectrum/LAPIS/compare/v0.2.9...v0.2.10) (2024-08-21)


### Features

* **lapis:** only allow regex search for fields that have `lapisAllowsRegexSearch: true` configured ([d146717](https://github.com/GenSpectrum/LAPIS/commit/d146717f9f39cc7d6fa786142b1389a125a55c0b)), closes [#898](https://github.com/GenSpectrum/LAPIS/issues/898)
* **lapis:** regex filtering for string columns [#898](https://github.com/GenSpectrum/LAPIS/issues/898) ([b3e7775](https://github.com/GenSpectrum/LAPIS/commit/b3e777554fde05e6ee9e6b789560468f947237e6))
* **lapis:** throw error when filtering by "equals" and "regex" for the same string field ([540d63a](https://github.com/GenSpectrum/LAPIS/commit/540d63a5e41c2693f93a39f6331736206e511416)), closes [#899](https://github.com/GenSpectrum/LAPIS/issues/899)

## [0.2.9](https://github.com/GenSpectrum/LAPIS/compare/v0.2.8...v0.2.9) (2024-08-19)


### Bug Fixes

* **lapis:** fix computation of downloaded file ending with multiple accept headers ([3b679a8](https://github.com/GenSpectrum/LAPIS/commit/3b679a86faec8b90f52c295d2d7ec659027ba4fb)), closes [#890](https://github.com/GenSpectrum/LAPIS/issues/890)
* **lapis:** never show whitelabel error page ([eb03345](https://github.com/GenSpectrum/LAPIS/commit/eb0334551dcf6c3a3972e4b95a887ffd056d8d07)), closes [#890](https://github.com/GenSpectrum/LAPIS/issues/890)

## [0.2.8](https://github.com/GenSpectrum/LAPIS/compare/v0.2.7...v0.2.8) (2024-07-30)


### Bug Fixes

* **lapis:** fix download file ending for csv-without-headers data format ([65afba0](https://github.com/GenSpectrum/LAPIS/commit/65afba063d6258f0d8efe7dc398d996da5f3881c)), closes [#871](https://github.com/GenSpectrum/LAPIS/issues/871)

## [0.2.7](https://github.com/GenSpectrum/LAPIS/compare/v0.2.6...v0.2.7) (2024-07-25)


### Features

* **lapis:** allow customizable filename for file downloads ([817d3f4](https://github.com/GenSpectrum/LAPIS/commit/817d3f45741e42c863aeee485c6a54a0b86aef99)), closes [#869](https://github.com/GenSpectrum/LAPIS/issues/869)

## [0.2.6](https://github.com/GenSpectrum/LAPIS/compare/v0.2.5...v0.2.6) (2024-07-18)


### Features

* **lapis:** auto remove entries from cache when heap limit is reached ([f804004](https://github.com/GenSpectrum/LAPIS/commit/f8040047450371191273086e9b159add3d5d2cb0))

## [0.2.5](https://github.com/GenSpectrum/LAPIS/compare/v0.2.4...v0.2.5) (2024-07-11)


### Features

* **lapis:** implement landing page when calling `/` [#856](https://github.com/GenSpectrum/LAPIS/issues/856) ([b886b7d](https://github.com/GenSpectrum/LAPIS/commit/b886b7d7b8e4d2a6bd939ceee2914a371c871b85))

## [0.2.4](https://github.com/GenSpectrum/LAPIS/compare/v0.2.3...v0.2.4) (2024-06-24)


### Bug Fixes

* **lapis-docs:** config generator: dateToSortBy, partitionBy and features is optional ([4e905e8](https://github.com/GenSpectrum/LAPIS/commit/4e905e8178eaebfe937764fc2fc95911db58dbe4))

## [0.2.3](https://github.com/GenSpectrum/LAPIS/compare/v0.2.2...v0.2.3) (2024-06-19)


### Bug Fixes

* **lapis:** nucleotideInsertionContains correctly handles segment ([4776a3e](https://github.com/GenSpectrum/LAPIS/commit/4776a3e9f48ed834ed64f24af28b05535e98d917))

## [0.2.2](https://github.com/GenSpectrum/LAPIS/compare/v0.2.1...v0.2.2) (2024-05-29)


### Features

* **lapis2:** use entrypoint.sh to allow passing JVM_OPTS through env variable ([#823](https://github.com/GenSpectrum/LAPIS/issues/823)) ([9b35b8a](https://github.com/GenSpectrum/LAPIS/commit/9b35b8aa1c76ab487fc775db42946bcac52a6b7f)), closes [#821](https://github.com/GenSpectrum/LAPIS/issues/821)

## [0.2.1](https://github.com/GenSpectrum/LAPIS/compare/v0.2.0...v0.2.1) (2024-05-27)


### Features

* **lapis2:** delete insertions metadata types [#804](https://github.com/GenSpectrum/LAPIS/issues/804) ([dd0ecd1](https://github.com/GenSpectrum/LAPIS/commit/dd0ecd12ad80f1e61b217d2f60d7247aff3ac2d9))

## [0.2.0](https://github.com/GenSpectrum/LAPIS/compare/v0.1.1...v0.2.0) (2024-05-23)


### ⚠ BREAKING CHANGES

* **lapis2:** throw exception on invalid variant query #797

### Features

* **lapis2:** clear cache when SILO is restarting ([6100bff](https://github.com/GenSpectrum/LAPIS/commit/6100bff487f6f0a9d3012414b66584019924e355))
* **lapis2:** make "maybe" mutation queries case-insensitive [#797](https://github.com/GenSpectrum/LAPIS/issues/797) ([0af9c7f](https://github.com/GenSpectrum/LAPIS/commit/0af9c7f01740d39768135d4fd4e1112c87a75af1))


### Bug Fixes

* **lapis2-docs:** relative links must not end with a `/` ([992210d](https://github.com/GenSpectrum/LAPIS/commit/992210d8cb0441de289fa71e1108bd3c1b35eecf))
* **lapis2:** also log which line of the SILO response failed to parse ([d1badea](https://github.com/GenSpectrum/LAPIS/commit/d1badea53d501435c0a26048d6ff0e874659ce39))
* **lapis2:** bring back request id header in OpenAPI docs ([eb75391](https://github.com/GenSpectrum/LAPIS/commit/eb7539164962f814d60e4920818d3f13c76c67e1)), closes [#627](https://github.com/GenSpectrum/LAPIS/issues/627)
* **lapis2:** log request id again ([26f83c9](https://github.com/GenSpectrum/LAPIS/commit/26f83c91eb51a0ccf0a30dd471480ac752d1dacb))
* **lapis2:** only accept a single variant query in a request [#798](https://github.com/GenSpectrum/LAPIS/issues/798) ([54df8e5](https://github.com/GenSpectrum/LAPIS/commit/54df8e5bfa432ea8c3ffdf00ea47a5fd3af29633))
* **lapis2:** throw exception on invalid variant query [#797](https://github.com/GenSpectrum/LAPIS/issues/797) ([980806a](https://github.com/GenSpectrum/LAPIS/commit/980806ac762e7186546edff3ea338569683dcc90))

## [0.1.1](https://github.com/GenSpectrum/LAPIS/compare/v0.1.0...v0.1.1) (2024-05-08)


### Features

* **lapis2:** allow filtering for null ([f680305](https://github.com/GenSpectrum/LAPIS/commit/f680305320a8a8c03a56902fd8754f25d167e935))

## [0.1.0](https://github.com/GenSpectrum/LAPIS/compare/v0.0.1...v0.1.0) (2024-05-07)


### ⚠ BREAKING CHANGES

* **lapis2:** read data from SILO as NDJSON

### Features

* adapt to changed SILO response structure ([6f58b5c](https://github.com/GenSpectrum/LAPIS/commit/6f58b5c27de8edfcc16e1ac931978a9fca10b36a))
* adapt variantFilter to Filters with columns and update tests ([88acb65](https://github.com/GenSpectrum/LAPIS/commit/88acb655616472d4af78733689da331c2f127994))
* add /sample to query paths [#501](https://github.com/GenSpectrum/LAPIS/issues/501) ([7ad9746](https://github.com/GenSpectrum/LAPIS/commit/7ad9746c52d7b80c9805b7f14df1c05d3d41b063))
* add access key parameter to /sample/info and remove downloadAsFile ([340f2ac](https://github.com/GenSpectrum/LAPIS/commit/340f2acf08ae49d6f9fb1965f1971fd22e21f618))
* add alignedNucleotideSequence, aminoAcidSequence endpoints ([575070a](https://github.com/GenSpectrum/LAPIS/commit/575070a31dfee6a3ff01e443d9b9241dcde11ae3))
* add aminoAcidInsertions endpoint returning json,csv and tsv ([bb3358e](https://github.com/GenSpectrum/LAPIS/commit/bb3358e84cd605728d1138db51f6f0a8f8f948a7))
* add dataFormat to swaggerUI for GET requests ([1514df7](https://github.com/GenSpectrum/LAPIS/commit/1514df72afa1294eb470ab27efa96a22ec121532))
* add description to response schema ([829448b](https://github.com/GenSpectrum/LAPIS/commit/829448b6d88dc10a7809f57c829436ebd97d42e2))
* add feature isSingleSegmentedSequence ([a90e331](https://github.com/GenSpectrum/LAPIS/commit/a90e3312dd742e789885495c74aef5643683f4dc))
* add fields to aggregated endpoint ([d183a0f](https://github.com/GenSpectrum/LAPIS/commit/d183a0f77cd9bbc419315a5299151e080fd8a616))
* add folder log to gitignore ([67a9aa9](https://github.com/GenSpectrum/LAPIS/commit/67a9aa94e6f44e246ac41e6fd529fc10c0f4bfa1))
* add info controller ([78f9c69](https://github.com/GenSpectrum/LAPIS/commit/78f9c69d3d9bad85f140ad2a79bbe25593ed6043))
* add info to lapis response ([afff4ae](https://github.com/GenSpectrum/LAPIS/commit/afff4ae12090759c6a274fdd181725420d1d49bc))
* add lineage queries for nextstrain, nextclade and gisaid ([e01acda](https://github.com/GenSpectrum/LAPIS/commit/e01acda5ab248a62490d7f0e67cb53cb7b627c79))
* add Maybe and bracket expression ([835b9c1](https://github.com/GenSpectrum/LAPIS/commit/835b9c17a3dff528536e99fe2e0f5c5b4b3b8a26))
* add NOf query ([217704e](https://github.com/GenSpectrum/LAPIS/commit/217704ed4db7107de3a0e35959e6af15b2ca9759))
* add not expression to variantQuery ([4b59e14](https://github.com/GenSpectrum/LAPIS/commit/4b59e1416d1e9006525be7395ddbe9148c6f3296))
* add nucleotideInsertions endpoint returning json,csv and tsv ([829b8e9](https://github.com/GenSpectrum/LAPIS/commit/829b8e95a63d841ee451f9e6b4a88aef8988c736))
* add Or expression to variantQuery ([5a0ef38](https://github.com/GenSpectrum/LAPIS/commit/5a0ef385fb64198fff655a465c3de9bebfb6b3f4))
* add Pangolineage_query ([c159ace](https://github.com/GenSpectrum/LAPIS/commit/c159ace5d82554ed2757596a39d7482d37083657))
* add sample to info route ([b703a9c](https://github.com/GenSpectrum/LAPIS/commit/b703a9c2ebe569213507ca72726c325caf944aa2))
* add unaligned nucleotide sequence route ([adda1dc](https://github.com/GenSpectrum/LAPIS/commit/adda1dc2107c7a6d8b2a3590a753312868371088))
* add variant query to FilterExpressionMapper ([64f0c8b](https://github.com/GenSpectrum/LAPIS/commit/64f0c8babf8b21a414128613e99111e91b71db5e))
* allow features to be empty ([a5bf1ea](https://github.com/GenSpectrum/LAPIS/commit/a5bf1ea5614f24c2308d8ddc482dfe652491606a))
* allow loweer case for mutations ([caa8713](https://github.com/GenSpectrum/LAPIS/commit/caa8713df7887f01187957167a388af7705a36b5))
* allow lower case for genes in variant queries ([5434e49](https://github.com/GenSpectrum/LAPIS/commit/5434e491cfa643b118bfb449b47448fae4a82866))
* allow lower case for insertions ([79c9f2d](https://github.com/GenSpectrum/LAPIS/commit/79c9f2d1b240b556c2bd457a821d9802ab2dbeca))
* allow lower case for segments and genes ([74b41bb](https://github.com/GenSpectrum/LAPIS/commit/74b41bba2f74c3f235175cdd2e244a70d9f3a024))
* allow lower case letters for mutations and insertions in variant queries ([fe3f8da](https://github.com/GenSpectrum/LAPIS/commit/fe3f8da0f11a9a250f6952446c5107dfccabc8dd))
* allow string arrays as filter for string and pango lineage fields [#507](https://github.com/GenSpectrum/LAPIS/issues/507) ([4d06713](https://github.com/GenSpectrum/LAPIS/commit/4d067132962d9c482294f6edcfca7b196055619a))
* allow that `fields` only contains the primary key in protected mode [#623](https://github.com/GenSpectrum/LAPIS/issues/623) ([0ac0709](https://github.com/GenSpectrum/LAPIS/commit/0ac070986c7bb9e1468704228fa7835e3ca858d6))
* allow upper and lowercase for queries ([b4ce361](https://github.com/GenSpectrum/LAPIS/commit/b4ce36137fd4059ade99afaae49efeee623cfa44))
* also enable returning TSV [#284](https://github.com/GenSpectrum/LAPIS/issues/284) ([9597e28](https://github.com/GenSpectrum/LAPIS/commit/9597e28f7d5494d7b7eeb7c6489f381b9e5cc36b))
* also get database config from info controller as YAML ([cd6536d](https://github.com/GenSpectrum/LAPIS/commit/cd6536d7ed28f1268e818a61b6018759b0d63989))
* also write logs to stdout ([a31522c](https://github.com/GenSpectrum/LAPIS/commit/a31522c9a85ec0d9329ca77aa37f001952c99e7b))
* amino acid and nucleotide insertion filters are case-insensitive ([667f487](https://github.com/GenSpectrum/LAPIS/commit/667f487abdf9124af83cfce7c49486f4fb4a6412))
* base implementation to provide the openness level in the config ([aff116c](https://github.com/GenSpectrum/LAPIS/commit/aff116ce691d79543dd97c9cbaccee09aee53cd1)), closes [#218](https://github.com/GenSpectrum/LAPIS/issues/218)
* change content type to text/plain when asking for csv/tsv without headers [#930](https://github.com/GenSpectrum/LAPIS/issues/930) ([8313996](https://github.com/GenSpectrum/LAPIS/commit/831399692fdf1bcce6fc9e4021e950c4ee8bc00f))
* configure CORS - allow all origins ([a7230f6](https://github.com/GenSpectrum/LAPIS/commit/a7230f6e0cb4d70d94e62454242a1df92d753e0d))
* **docs:** generate correct URLs for nucleotide sequences endpoints in multi-segmented case [#521](https://github.com/GenSpectrum/LAPIS/issues/521) ([6058b99](https://github.com/GenSpectrum/LAPIS/commit/6058b9923f399c89f99dbc7fbc57eac6c5d231af))
* **docs:** references/additional-request-properties [#604](https://github.com/GenSpectrum/LAPIS/issues/604) ([837e474](https://github.com/GenSpectrum/LAPIS/commit/837e4741ce27a2d85641a452c3ac9ab2d5f5490e))
* **docs:** transfer ambiguous symbols explanation [#551](https://github.com/GenSpectrum/LAPIS/issues/551) ([066f5b6](https://github.com/GenSpectrum/LAPIS/commit/066f5b65d9a4be7ca55a508aa66ec69b3f1f435a))
* document access key in swagger docs ([0cd3070](https://github.com/GenSpectrum/LAPIS/commit/0cd307047218bcc8ceb6890ba237df8a4bfe9976)), closes [#218](https://github.com/GenSpectrum/LAPIS/issues/218)
* e2e tests for filter by insertions ([fe8f0b9](https://github.com/GenSpectrum/LAPIS/commit/fe8f0b984895ed0a3a6775083658f07485e9a72c))
* enable /aggregated to return the data as CSV ([893ccca](https://github.com/GenSpectrum/LAPIS/commit/893cccac1a98acfa037677c18e5a8bc3035294cc))
* enable for operating behind a proxy that modifies the url ([78f0231](https://github.com/GenSpectrum/LAPIS/commit/78f0231e9a653841d5838c3859f09aea9002d04a))
* filter by insertions at all endpoints ([3376cb7](https://github.com/GenSpectrum/LAPIS/commit/3376cb79c12e00cb99f27184825de01dd6994e16))
* fix authentication, don't document authentication for now [#553](https://github.com/GenSpectrum/LAPIS/issues/553) ([f593073](https://github.com/GenSpectrum/LAPIS/commit/f593073c8571f295af0ca0c6fcdcb8da7a9143aa))
* forward Retry-After header when SILO is not available yet [#667](https://github.com/GenSpectrum/LAPIS/issues/667) ([62bcc7c](https://github.com/GenSpectrum/LAPIS/commit/62bcc7ce7b1966c10a2bab6e6e287a932fd1a668))
* get access key from request and read valid access keys from file ([4e07a6b](https://github.com/GenSpectrum/LAPIS/commit/4e07a6bcf7a95880ebe0c5322fdff5ef1178fa45)), closes [#218](https://github.com/GenSpectrum/LAPIS/issues/218)
* handle int and float columns ([d978a04](https://github.com/GenSpectrum/LAPIS/commit/d978a041decba559308c2dc50b8f5ec0e0845bae))
* handle reverse proxy headers ([8b80214](https://github.com/GenSpectrum/LAPIS/commit/8b8021407986cf73c9e35ff8d56fd7d79eb4ca75))
* implement /aminoAcidMutations ([d270104](https://github.com/GenSpectrum/LAPIS/commit/d270104fdcb9f3784917c4a324fc0f6f5d4359ca))
* implement /details endpoint ([aed93e9](https://github.com/GenSpectrum/LAPIS/commit/aed93e9e32dc400b8c21b18d9ada5b661deffc11)), closes [#283](https://github.com/GenSpectrum/LAPIS/issues/283)
* implement a request cache for mutation and insertion queries [#137](https://github.com/GenSpectrum/LAPIS/issues/137) ([17ff89c](https://github.com/GenSpectrum/LAPIS/commit/17ff89cbeef2ef118e4e2c85b0c66d51e8034939))
* implement a request id to trace requests [#586](https://github.com/GenSpectrum/LAPIS/issues/586) ([194e7fd](https://github.com/GenSpectrum/LAPIS/commit/194e7fd2682d62080ef4f32c0a93aec5472a2451))
* implement amino acid mutation filters ([f33c0ff](https://github.com/GenSpectrum/LAPIS/commit/f33c0ff25294dfee8a4d104671aa0f508da48caa))
* implement amino acid mutations in advanced variant queries ([85d0d82](https://github.com/GenSpectrum/LAPIS/commit/85d0d82f049c8a663042721ecf6411aaf759dd6b))
* implement compressing the response as zstd and gzip [#600](https://github.com/GenSpectrum/LAPIS/issues/600) ([d6e8d9d](https://github.com/GenSpectrum/LAPIS/commit/d6e8d9d7d759da85eac0e1ef23e508751b24d460))
* implement downloadAsFile [#599](https://github.com/GenSpectrum/LAPIS/issues/599) ([c522296](https://github.com/GenSpectrum/LAPIS/commit/c52229612280b9d36b0ff1a2dfaa8cb9436cf558))
* implement leftover variant query parts [#498](https://github.com/GenSpectrum/LAPIS/issues/498) ([556552f](https://github.com/GenSpectrum/LAPIS/commit/556552f000aaa9f8233af0e98d7784eeee8c9ac1))
* implement maybe mutation filters [#551](https://github.com/GenSpectrum/LAPIS/issues/551) ([fab1c72](https://github.com/GenSpectrum/LAPIS/commit/fab1c72be10cb4ff978621d99fbf85f2cb32651b))
* implement orderBy, limit and offset ([0a1dbe7](https://github.com/GenSpectrum/LAPIS/commit/0a1dbe77cc4e0e4ac0ce22329c2559ccf33fc9a6)), closes [#290](https://github.com/GenSpectrum/LAPIS/issues/290)
* implement the header parameter "headers=false" to disable the header in the returned CSV/TSV [#624](https://github.com/GenSpectrum/LAPIS/issues/624) ([a216e0c](https://github.com/GenSpectrum/LAPIS/commit/a216e0cb4bf40abc500e79a2c22aad7af02becd4))
* include link to GitHub issues in LapisInfo [#692](https://github.com/GenSpectrum/LAPIS/issues/692) ([ea42ac2](https://github.com/GenSpectrum/LAPIS/commit/ea42ac2ad8527286662f86e44ce870d8f48564a5))
* introduce SiloNotImplementedError ([4f94a06](https://github.com/GenSpectrum/LAPIS/commit/4f94a06cbbbb6a07efa895fd2805f0c705199ff5))
* **lapis2:** implement boolean columns ([7718b4f](https://github.com/GenSpectrum/LAPIS/commit/7718b4fe2c5f9785df4d0372060133bec71fc25c)), closes [#740](https://github.com/GenSpectrum/LAPIS/issues/740)
* **lapis2:** read data from SILO as NDJSON ([767b19d](https://github.com/GenSpectrum/LAPIS/commit/767b19dfb4222b550affde62b77fa370f0337da3)), closes [#741](https://github.com/GenSpectrum/LAPIS/issues/741)
* **lapis2:** stream data from SILO ([8fcf360](https://github.com/GenSpectrum/LAPIS/commit/8fcf36058ac12c0d2faa91cab5a50a757da2bc16)), closes [#744](https://github.com/GenSpectrum/LAPIS/issues/744)
* **lapis2:** support url encoded form POST requests ([f2f62b1](https://github.com/GenSpectrum/LAPIS/commit/f2f62b16f4e46f041875464042948d7a2e621e3b)), closes [#754](https://github.com/GenSpectrum/LAPIS/issues/754)
* log to files again (additionally to stdout) [#692](https://github.com/GenSpectrum/LAPIS/issues/692) ([1acedad](https://github.com/GenSpectrum/LAPIS/commit/1acedad0abe29200258fa3762db8cc2ee0214311))
* log whether request was cached [#717](https://github.com/GenSpectrum/LAPIS/issues/717) ([3de90f1](https://github.com/GenSpectrum/LAPIS/commit/3de90f1b42374f0554543f2c6edac729c2d83e6e))
* make fields case-insensitive [#502](https://github.com/GenSpectrum/LAPIS/issues/502) ([45e931e](https://github.com/GenSpectrum/LAPIS/commit/45e931e5f098cf17d3820274b47457929ab80b0a))
* make headers accessible to browser despite CORS ([4877c04](https://github.com/GenSpectrum/LAPIS/commit/4877c04054b274d8db9c7cc73f337cc8120126b9))
* make it possible to return data from /details as CSV [#284](https://github.com/GenSpectrum/LAPIS/issues/284) ([151e18f](https://github.com/GenSpectrum/LAPIS/commit/151e18f88682d35b38075bfed1826b4265d2ba8b))
* Mention that it's LAPIS' error page. ([7c365ce](https://github.com/GenSpectrum/LAPIS/commit/7c365ce7d1e5837dbdea295f89b16246431e7657))
* nucleotideMutations ary aminoAcidMutations endpoint return CSV/TSV ([cc3926c](https://github.com/GenSpectrum/LAPIS/commit/cc3926c8cb029cbc3c02a96ecfc4d0afe84edab9))
* pass on errors from SILO ([7f6153d](https://github.com/GenSpectrum/LAPIS/commit/7f6153da72e1e245781ce3935368db3ea8eea063))
* pass request id to SILO ([901e08a](https://github.com/GenSpectrum/LAPIS/commit/901e08addc9f65725149a16772a896078622840c))
* provide data for SILO in e2e tests ([4f74c62](https://github.com/GenSpectrum/LAPIS/commit/4f74c626f495deabdf428a658782b8a0f952883e))
* provide default values for file locations in Docker image ([e2248ac](https://github.com/GenSpectrum/LAPIS/commit/e2248ac41500a02b9e43dbd0730259d2888e3c91))
* provide full reference genome, and database config to new endpoints ([e406023](https://github.com/GenSpectrum/LAPIS/commit/e40602300286b2948a9c8e16fdc8d4963e2a1f4a))
* return a standard problem detail instead of a custom error format ([5f89b50](https://github.com/GenSpectrum/LAPIS/commit/5f89b50f38fb0deb3a979e3e8438bb0b3f86bbc0))
* return bad request error when unknown compression format in request [#647](https://github.com/GenSpectrum/LAPIS/issues/647) ([decaea5](https://github.com/GenSpectrum/LAPIS/commit/decaea5a94b60553318b7df87c4f25ac793e885e))
* return data version in each header ([27ecd70](https://github.com/GenSpectrum/LAPIS/commit/27ecd70116a9526954c1b83c1091cfba9d11261b))
* return structured mutation and insertion responses [#718](https://github.com/GenSpectrum/LAPIS/issues/718) ([af38e93](https://github.com/GenSpectrum/LAPIS/commit/af38e93a22dd83fc8cceb096443ecac78abe88cb))
* set Content-Type header to application/gzip|zstd when the compression property in the request was set [#665](https://github.com/GenSpectrum/LAPIS/issues/665) ([5592857](https://github.com/GenSpectrum/LAPIS/commit/5592857a6d170b32c7318ae00a3aa132d1cd6d77))
* show instance name on "not found" page ([4e444f1](https://github.com/GenSpectrum/LAPIS/commit/4e444f14d7305e9063b8b84b67c66269f9e960d2))
* stick to the default of having config value keys in camel case ([b14c91e](https://github.com/GenSpectrum/LAPIS/commit/b14c91ef88968d93dd3c3aec06e54abc6191aed1))
* support order by random [#658](https://github.com/GenSpectrum/LAPIS/issues/658) ([598b05f](https://github.com/GenSpectrum/LAPIS/commit/598b05ffa793631e8448c294a1bffd1e435e0673))
* throw more specialized exception to handle bad requests ([b8b86c2](https://github.com/GenSpectrum/LAPIS/commit/b8b86c236fe128f2724547db8d4e12384d4e79c2))
* try whether also caching aggregated queries makes cov spectrum faster ([bbfaf22](https://github.com/GenSpectrum/LAPIS/commit/bbfaf2270ddb0870122c8be7928d9d86be0713cd))
* use multiple access keys ([3ecc11a](https://github.com/GenSpectrum/LAPIS/commit/3ecc11a039005b2d5ba36095af9d84fdd4bc329d))
* wrap response data to match LAPIS 1 structure ([#324](https://github.com/GenSpectrum/LAPIS/issues/324)) ([e1976cc](https://github.com/GenSpectrum/LAPIS/commit/e1976ccf7bcac2a31b77cdfd039c26ede91d6be1))


### Bug Fixes

* add info route to endpoints that server aggregated data to allow access ([5b10e2b](https://github.com/GenSpectrum/LAPIS/commit/5b10e2b12e1021041fb01f786ccb6ec8543193b6))
* allow access in authorized mode when `fields` is specified non-fine-grained ([eaa832c](https://github.com/GenSpectrum/LAPIS/commit/eaa832cf4cc90692fe26872f63998033ceae066b))
* allow stop codon symbol for AminoAcidMutations ([74cfa74](https://github.com/GenSpectrum/LAPIS/commit/74cfa748454c0b010664570a8bf5441ec6d262e2))
* consider context path in Swagger UI link ([4b12b53](https://github.com/GenSpectrum/LAPIS/commit/4b12b53c189fbed920569d00e36f749d38019158))
* consider only servlet URL when checking auth ([0006ac2](https://github.com/GenSpectrum/LAPIS/commit/0006ac2d604f0d485c7cce8f75517f5a05781de2))
* consider only servlet URL when checking auth behind a proxy ([6b1767a](https://github.com/GenSpectrum/LAPIS/commit/6b1767aab15338b68cf9b1a54ae3e5ae322780a7))
* correct spelling ([1971713](https://github.com/GenSpectrum/LAPIS/commit/197171397ded4cf0ce5fea7b3e83ccb5209b36cd))
* details does no longer return insertions ([3686658](https://github.com/GenSpectrum/LAPIS/commit/3686658caeb69eabd8b6723dc8e09b06dd32650f))
* don't set Transfer-Encoding twice [#600](https://github.com/GenSpectrum/LAPIS/issues/600) ([7e49aa5](https://github.com/GenSpectrum/LAPIS/commit/7e49aa5e03bf296f75ebe82fd96f7775efe83978))
* don't store logs in files [#405](https://github.com/GenSpectrum/LAPIS/issues/405) ([1ca90f7](https://github.com/GenSpectrum/LAPIS/commit/1ca90f7b4181121efbf675ba0ffa38931a86f5e5))
* exact n of query with more elements than n ([1402019](https://github.com/GenSpectrum/LAPIS/commit/140201999099378e5f847b472b6653044a6b5bb9))
* file ending when downloading compressed file [#685](https://github.com/GenSpectrum/LAPIS/issues/685) ([6a51de0](https://github.com/GenSpectrum/LAPIS/commit/6a51de0da7c0cab4ef6bbf366f6902f5635c8c1c))
* import of property ([848f4b6](https://github.com/GenSpectrum/LAPIS/commit/848f4b620158a75797cc172234970d195669f65e))
* **lapis2:** prefer zstd over gzip [#738](https://github.com/GenSpectrum/LAPIS/issues/738) ([1fb67ac](https://github.com/GenSpectrum/LAPIS/commit/1fb67acd22e272f897b005853bf038eddd5d6e0d))
* make stop codon a valid symbolFrom for amino acid mutations ([43e5e9e](https://github.com/GenSpectrum/LAPIS/commit/43e5e9e86410145e796ce2e0a2e6767eee19d0d7))
* orderBy is an array ([0260036](https://github.com/GenSpectrum/LAPIS/commit/02600361ca444a07b7999b73d47b9c824090f68b))
* recognition of which endpoint was called to determine the filename of a download ([6c1674c](https://github.com/GenSpectrum/LAPIS/commit/6c1674c985f877b3e23c8fe2d985a06d9977494a))
* reduce log level when unable to read from cached request ([6810696](https://github.com/GenSpectrum/LAPIS/commit/68106968d25a29ddfc0d32fd99122f6308b16b82))
* remove header output from mutations and insertion endpoints ([ffd6b55](https://github.com/GenSpectrum/LAPIS/commit/ffd6b558523c41d7b3566bf70a89ad35f61ee256))
* remove request id header -&gt; make Swagger UI work again [#610](https://github.com/GenSpectrum/LAPIS/issues/610) ([0afa2a5](https://github.com/GenSpectrum/LAPIS/commit/0afa2a5e07543554962146e69491713265303415))
* return valid gzip when LAPIS returns an error response [#656](https://github.com/GenSpectrum/LAPIS/issues/656) ([db1c6cb](https://github.com/GenSpectrum/LAPIS/commit/db1c6cb77a16fcc00e59dd78d61ddee6d1c0ce94))
* Sending unknown value in fields returns incomprehensible error ([107396d](https://github.com/GenSpectrum/LAPIS/commit/107396deca9ed1a2514529056db4c582d25349d5))
* set default min proportion ([d033b34](https://github.com/GenSpectrum/LAPIS/commit/d033b344395bedd1c44d4e860d6facd9852d953e))
* speed up compressing responses [#717](https://github.com/GenSpectrum/LAPIS/issues/717) ([1624580](https://github.com/GenSpectrum/LAPIS/commit/16245803659269ae239edb8abff9f73ba9357722))
* use authorization filter before other filters [#660](https://github.com/GenSpectrum/LAPIS/issues/660) ([0dab1e7](https://github.com/GenSpectrum/LAPIS/commit/0dab1e7e765a1250eb1ed06bd894ec7dc0713b5a))
* use updated config ([d9d5a1a](https://github.com/GenSpectrum/LAPIS/commit/d9d5a1a1f307a8909adf5c2fb6c9724c8089935f))
* variant query with nextcladePangolineageQuery ([9158575](https://github.com/GenSpectrum/LAPIS/commit/915857543f28e4d2ab5d56d8cfbceb6071952cef))
* write empty string to CSV/TSV for null values [#708](https://github.com/GenSpectrum/LAPIS/issues/708) ([c8872ba](https://github.com/GenSpectrum/LAPIS/commit/c8872badc135a7e86c522f0c360db447b4f62ee3))
