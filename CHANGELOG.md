# Changelog

## [3.0.3](https://github.com/emirhannaneli/service-utils/compare/service-utils-v3.0.2...service-utils-v3.0.3) (2026-12-26)


### Build System

* Gradle 9.9.4 and commons-lang3 3.21.0 (security) ([b54ae8a](https://github.com/emirhannaneli/service-utils/commit/b54ae8a1a32b3b970d045b8d2b92970cc477e724))
* Gradle 9.9.4 and commons-lang3 3.21.0 (security) ([a48e564](https://github.com/emirhannaneli/service-utils/commit/a48e5642a515e803bff297d956ab9387dc4caa88))

## [3.0.2](https://github.com/emirhannaneli/service-utils/compare/service-utils-v3.0.1...service-utils-v3.0.2) (2026-12-08)


### Bug Fixes

* bulkResponseOf keeps using BaseModel.matches ([#9](https://github.com/emirhannaneli/service-utils/issues/9)) ([b275397](https://github.com/emirhannaneli/service-utils/commit/b2753971c890b40774aaa6105f10c1c565cc4e1e))

## [3.0.1](https://github.com/emirhannaneli/service-utils/compare/service-utils-v3.0.0...service-utils-v3.0.1) (2026-12-08)


### Bug Fixes

* cap bulk ids and search terms, index bulk response lookup ([#7](https://github.com/emirhannaneli/service-utils/issues/7)) ([be97719](https://github.com/emirhannaneli/service-utils/commit/be977190c3b4f4cd58d82f947d89248974713d1c))

## [3.0.0](https://github.com/emirhannaneli/service-utils/compare/service-utils-v2.1.0...service-utils-v3.0.0) (2026-11-23)


### ⚠ BREAKING CHANGES

* RequestTool header accessors (userAgent, referer, accept, ...) return String? instead of throwing when the header is absent. snakeyaml, joda-time, aspectjrt, jackson-module-afterburner, kotlinx-coroutines-core and kotlin-script-runtime are no longer transitive dependencies. HTTP 500 responses carry no details unless lubble.expose-exception-details is enabled. page sizes above lubble.pagination.max-size (default 1000) are reduced to it. Elasticsearch criteria queries without a field list return only id, pk, sk, createdAt and updatedAt. search terms are matched literally (LIKE wildcards and regex metacharacters are no longer interpreted), and toCacheKey() produces different keys.

### Features

* upgrade toolchain and dependencies, harden security and fix correctness bugs ([651b2a2](https://github.com/emirhannaneli/service-utils/commit/651b2a201cd357f61588c26c8cfde6f8a2c9c764))


### Documentation

* document installation, configuration and the release flow ([48ebdf8](https://github.com/emirhannaneli/service-utils/commit/48ebdf80789bb9f24daab507e1beb63fdeb9566c))
