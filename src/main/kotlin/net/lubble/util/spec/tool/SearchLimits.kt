package net.lubble.util.spec.tool

/** Search input caps: each extra term adds an AND of per-field predicates, so an unbounded query is a DoS vector. */
internal const val MAX_SEARCH_TERMS = 10
internal const val MAX_SEARCH_TERM_LENGTH = 100
