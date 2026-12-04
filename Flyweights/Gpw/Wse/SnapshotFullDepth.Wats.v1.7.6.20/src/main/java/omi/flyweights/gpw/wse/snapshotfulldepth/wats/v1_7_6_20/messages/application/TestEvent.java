package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.EventType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.TextView;

/**
 * Represents the TestEvent message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Test event
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TestEvent extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Test Event";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 201;

    /**
     * Where {@link #scenarioName()} starts, from the message's start.
     */
    public static final int SCENARIO_NAME_OFFSET = 0;

    /**
     * Where {@link #eventType()} starts, from the message's start.
     */
    public static final int EVENT_TYPE_OFFSET = 200;

    private final TextView scenarioNameView = new TextView(200, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TestEvent() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Test scenario name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView scenarioName() {
        return scenarioNameView.wrap(buffer, offset + SCENARIO_NAME_OFFSET);
    }

    /**
     * Test event type
     *
     * @return the value, or null when the protocol declares none for {@link #eventTypeRaw()}
     */
    public EventType eventType() {
        return EventType.get(eventTypeRaw());
    }

    /**
     * Test event type
     *
     * @return the value as it was sent
     */
    public short eventTypeRaw() {
        return (short) (buffer.getByte(offset + EVENT_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("scenarioName=").append(scenarioName());
        EventType eventType = eventType();
        if (eventType == null) {
            builder.append(", eventType=").append(eventTypeRaw());
        }
        else {
            builder.append(", eventType=").append(eventType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
