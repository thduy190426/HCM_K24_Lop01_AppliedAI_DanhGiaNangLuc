package vn.rikkei.helpdesk.ai;

import java.util.List;

public record TriageResponse(
        String category,
        String priority,
        List<ArticleSummary> articles,
        String replyDraft,
        boolean needsReview,
        String model) {
}
