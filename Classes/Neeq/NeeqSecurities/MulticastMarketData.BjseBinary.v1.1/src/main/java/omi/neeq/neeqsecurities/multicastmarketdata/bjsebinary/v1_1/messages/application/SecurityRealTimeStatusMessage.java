package omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.ChannelNoField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.NoSwitchField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.OrigTimeField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.SecurityIdField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.SecurityIdSourceField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.SecuritySymbolField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.groups.SwitchEntry;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.groups.SwitchList;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.types.Field;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.types.Message;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.types.PrintOptions;

/**
 * Represents the SecurityRealTimeStatusMessage message from the MulticastMarketData protocol.
 *
 * <p>Real time status of a security, published every 10 minutes; the switch types are not yet enabled.</p>
 */
public final class SecurityRealTimeStatusMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 66;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Security Real Time Status Message";

    /**
     * Time the channel heartbeat was generated
     */
    private final OrigTimeField origTime = new OrigTimeField();

    /**
     * Channel code
     */
    private final ChannelNoField channelNo = new ChannelNoField();

    /**
     * Security code, six digits behind two leading spaces
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * Security code source, behind one leading space
     */
    private final SecurityIdSourceField securityIdSource = new SecurityIdSourceField();

    /**
     * Security short name
     */
    private final SecuritySymbolField securitySymbol = new SecuritySymbolField();

    /**
     * Number of switches
     */
    private final NoSwitchField noSwitch = new NoSwitchField();

    /**
     * One entry per security switch, giving its type and status
     */
    private final SwitchList switchValue = new SwitchList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(origTime, channelNo, securityId, securityIdSource, securitySymbol, noSwitch);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time the channel heartbeat was generated
     *
     * @return the OrigTime field
     */
    public OrigTimeField origTime() {
        return origTime;
    }

    /**
     * Channel code
     *
     * @return the ChannelNo field
     */
    public ChannelNoField channelNo() {
        return channelNo;
    }

    /**
     * Security code, six digits behind two leading spaces
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * Security code source, behind one leading space
     *
     * @return the SecurityIdSource field
     */
    public SecurityIdSourceField securityIdSource() {
        return securityIdSource;
    }

    /**
     * Security short name
     *
     * @return the SecuritySymbol field
     */
    public SecuritySymbolField securitySymbol() {
        return securitySymbol;
    }

    /**
     * Number of switches
     *
     * @return the NoSwitch field
     */
    public NoSwitchField noSwitch() {
        return noSwitch;
    }

    /**
     * One entry per security switch, giving its type and status
     *
     * <p>Encode writes this list's size to the NoSwitch field.</p>
     *
     * @return the Switch entries
     */
    public SwitchList switchValue() {
        return switchValue;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + switchValue.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!origTime.parse(data, cursor)) {
            return false;
        }
        cursor += OrigTimeField.BYTE_LENGTH;
        if (!channelNo.parse(data, cursor)) {
            return false;
        }
        cursor += ChannelNoField.BYTE_LENGTH;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!securityIdSource.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdSourceField.BYTE_LENGTH;
        if (!securitySymbol.parse(data, cursor)) {
            return false;
        }
        cursor += SecuritySymbolField.BYTE_LENGTH;
        if (!noSwitch.parse(data, cursor)) {
            return false;
        }
        cursor += NoSwitchField.BYTE_LENGTH;
        if (!switchValue.parse(data, cursor, end, noSwitch.value())) {
            return false;
        }
        cursor += switchValue.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        noSwitch.value(switchValue.size());
        int cursor = offset;
        cursor = origTime.encode(data, cursor);
        cursor = channelNo.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = securityIdSource.encode(data, cursor);
        cursor = securitySymbol.encode(data, cursor);
        cursor = noSwitch.encode(data, cursor);
        cursor = switchValue.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        switchValue.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != noSwitch && !field.isRecognized()) {
                return false;
            }
        }
        return switchValue.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != noSwitch && !field.isValid()) {
                return false;
            }
        }
        if (!switchValue.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        if (!origTime.isDecoded()) {
            return Optional.of(origTime);
        }
        if (!channelNo.isDecoded()) {
            return Optional.of(channelNo);
        }
        if (!securityId.isDecoded()) {
            return Optional.of(securityId);
        }
        if (!securityIdSource.isDecoded()) {
            return Optional.of(securityIdSource);
        }
        if (!securitySymbol.isDecoded()) {
            return Optional.of(securitySymbol);
        }
        if (!noSwitch.isDecoded()) {
            return Optional.of(noSwitch);
        }
        if (!switchValue.isDecoded()) {
            return Optional.of(switchValue.failedEntry().flatMap(SwitchEntry::failedAt).orElse(noSwitch));
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "OrigTime" -> Optional.of(origTime);
            case "ChannelNo" -> Optional.of(channelNo);
            case "SecurityId" -> Optional.of(securityId);
            case "SecurityIdSource" -> Optional.of(securityIdSource);
            case "SecuritySymbol" -> Optional.of(securitySymbol);
            case "NoSwitch" -> Optional.of(noSwitch);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecurityRealTimeStatusMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(switchValue.diffFields(message.switchValue));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(", ");
            switchValue.toFormattedString(builder, options);
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
        switchValue.toFormattedString(builder, nested);
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecurityRealTimeStatusMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && switchValue.equals(message.switchValue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, switchValue);
    }
}
