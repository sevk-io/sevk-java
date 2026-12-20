package io.sevk.resources;

import io.sevk.SevkClient;
import io.sevk.types.AudienceScopedListParams;
import io.sevk.types.CreateSegmentRequest;
import io.sevk.types.DeleteResponse;
import io.sevk.types.PreviewSegmentRequest;
import io.sevk.types.PreviewSegmentResponse;
import io.sevk.types.Segment;
import io.sevk.types.SegmentCalculateResponse;
import io.sevk.types.SegmentListResponse;
import io.sevk.types.UpdateSegmentRequest;

public class Segments {
    private final SevkClient client;

    public Segments(SevkClient client) {
        this.client = client;
    }

    /** Lists segments. */
    public SegmentListResponse list() {
        return list(null);
    }

    /** Lists segments. */
    public SegmentListResponse list(AudienceScopedListParams params) {
        return client.get("/segments", AudienceScopedListQuery.from(params), SegmentListResponse.class);
    }

    /** Creates a segment. */
    public Segment create(CreateSegmentRequest request) {
        return client.post("/segments", request, Segment.class);
    }

    /** Previews the contacts a set of rules matches without saving a segment. */
    public PreviewSegmentResponse preview(PreviewSegmentRequest request) {
        return client.post("/segments/preview", request, PreviewSegmentResponse.class);
    }

    /** Gets a segment. */
    public Segment get(String id) {
        return client.get(SevkClient.path("segments", id), Segment.class);
    }

    /** Updates a segment. */
    public Segment update(String id, UpdateSegmentRequest request) {
        return client.put(SevkClient.path("segments", id), request, Segment.class);
    }

    /** Deletes a segment. */
    public DeleteResponse delete(String id) {
        return client.delete(SevkClient.path("segments", id), DeleteResponse.class);
    }

    /** Recounts the contacts in a segment. */
    public SegmentCalculateResponse calculate(String id) {
        return client.post(SevkClient.path("segments", id, "calculate"), SegmentCalculateResponse.class);
    }
}
