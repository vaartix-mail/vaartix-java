package com.vaartix;

import java.time.Instant;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Filters and paging for {@link Vaartix.Emails#list(ListEmailsRequest)}. Unset fields are left out.
 *
 * <pre>{@code
 * vaartix.emails().list(new ListEmailsRequest()
 *     .tag("plan:pro")
 *     .since("2026-12-01")
 *     .until(Instant.now()));
 * }</pre>
 */
public class ListEmailsRequest {
  private final Map<String, String> params = new LinkedHashMap<>();

  private ListEmailsRequest set(String name, String value) {
    if (value == null || value.isEmpty()) params.remove(name);
    else params.put(name, value);
    return this;
  }

  /** 1 to 100 (default 20). 0 or less leaves it out. */
  public ListEmailsRequest limit(int limit) { return set("limit", limit > 0 ? String.valueOf(limit) : null); }

  /** Emails older than this email ID. Pass the last email's ID with the same filters for the next page. */
  public ListEmailsRequest before(String before) { return set("before", before); }

  /** Only emails with this status, e.g. {@code bounced}. */
  public ListEmailsRequest status(String status) { return set("status", status); }

  /** Matches recipients and subjects. */
  public ListEmailsRequest search(String search) { return set("search", search); }

  /** Only emails from the last this many days. 0 or less leaves it out. */
  public ListEmailsRequest days(int days) { return set("days", days > 0 ? String.valueOf(days) : null); }

  /** Only emails sent with this API key. */
  public ListEmailsRequest apiKeyId(String apiKeyId) { return set("apiKeyId", apiKeyId); }

  /**
   * Emails with a tag of this name ({@code order}), or with this exact name and value
   * ({@code order:1234}). Only the first colon splits.
   */
  public ListEmailsRequest tag(String tag) { return set("tag", tag); }

  /** Only emails sent from this sending domain. */
  public ListEmailsRequest domainId(String domainId) { return set("domainId", domainId); }

  /**
   * Emails created at or after this time (inclusive): a date ({@code 2026-12-01}, midnight UTC) or an
   * ISO 8601 time with {@code Z} or an offset ({@code 2026-12-01T09:30:00+05:30}).
   */
  public ListEmailsRequest since(String since) { return set("since", since); }

  /** Emails created at or after this instant (inclusive), sent as UTC with {@code Z}. */
  public ListEmailsRequest since(Instant since) { return set("since", iso(since)); }

  /** Emails created at or after this time (inclusive), sent as UTC with {@code Z}. */
  public ListEmailsRequest since(OffsetDateTime since) { return set("since", iso(since == null ? null : since.toInstant())); }

  /** Emails created on or after this date (midnight UTC, inclusive). */
  public ListEmailsRequest since(LocalDate since) { return set("since", since == null ? null : since.toString()); }

  /** Emails created before this time (exclusive). Same formats as {@link #since(String)}. */
  public ListEmailsRequest until(String until) { return set("until", until); }

  /** Emails created before this instant (exclusive), sent as UTC with {@code Z}. */
  public ListEmailsRequest until(Instant until) { return set("until", iso(until)); }

  /** Emails created before this time (exclusive), sent as UTC with {@code Z}. */
  public ListEmailsRequest until(OffsetDateTime until) { return set("until", iso(until == null ? null : until.toInstant())); }

  /** Emails created before this date (midnight UTC, exclusive). */
  public ListEmailsRequest until(LocalDate until) { return set("until", until == null ? null : until.toString()); }

  private static String iso(Instant t) { return t == null ? null : t.truncatedTo(ChronoUnit.MILLIS).toString(); }

  String toQuery() {
    return params.entrySet().stream()
        .map(e -> e.getKey() + "=" + Vaartix.esc(e.getValue()))
        .collect(Collectors.joining("&"));
  }
}
