package net.coralclient.hud;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Tracks left/right mouse clicks within a rolling one-second window to report
 * clicks-per-second. Fed by {@code MouseMixin} on raw button-press events so
 * the count is accurate above the 20 Hz tick rate.
 */
public final class ClickManager {

    private static final long WINDOW_MS = 1000L;

    private static final Deque<Long> leftClicks = new ArrayDeque<>();
    private static final Deque<Long> rightClicks = new ArrayDeque<>();

    private ClickManager() {
    }

    public static void onLeftClick() {
        leftClicks.addLast(System.currentTimeMillis());
    }

    public static void onRightClick() {
        rightClicks.addLast(System.currentTimeMillis());
    }

    public static int getLeftCps() {
        return countRecent(leftClicks);
    }

    public static int getRightCps() {
        return countRecent(rightClicks);
    }

    private static int countRecent(Deque<Long> clicks) {
        long cutoff = System.currentTimeMillis() - WINDOW_MS;
        while (!clicks.isEmpty() && clicks.peekFirst() < cutoff) {
            clicks.pollFirst();
        }
        return clicks.size();
    }
}
