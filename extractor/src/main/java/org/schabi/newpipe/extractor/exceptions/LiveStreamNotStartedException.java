package org.schabi.newpipe.extractor.exceptions;

/**
 * VideoPrime: a scheduled live stream (or premiere) that has not started yet. It will be
 * playable later, so apps can wait and try again instead of reporting an error.
 */
public class LiveStreamNotStartedException extends ContentNotAvailableException {
    /** Scheduled start in seconds since the epoch, or -1 if the service did not say. */
    private final long scheduledStartEpochSeconds;

    public LiveStreamNotStartedException(final String message,
                                         final long scheduledStartEpochSeconds) {
        super(message);
        this.scheduledStartEpochSeconds = scheduledStartEpochSeconds;
    }

    public long getScheduledStartEpochSeconds() {
        return scheduledStartEpochSeconds;
    }
}
