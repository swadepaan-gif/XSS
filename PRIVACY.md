# Privacy status

Nova uses GeckoView to load websites the user opens. This starter build has no analytics SDK or ad SDK intentionally added.

This is not yet the full privacy implementation described in the product plan. GPC, RFP, tracker blocking, DNS-over-HTTPS, cookie partitioning, and per-site permission enforcement are not verified or complete. Do not describe this build as providing those protections until the corresponding engine integrations and tests exist.

Website requests are sent to the sites the user visits. Search text is sent to DuckDuckGo when using the default search behavior.
