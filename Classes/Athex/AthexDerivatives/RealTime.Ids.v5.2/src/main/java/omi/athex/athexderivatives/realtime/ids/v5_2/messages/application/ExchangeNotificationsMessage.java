package omi.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.NotificationHeadlineInEnglishField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.NotificationHeadlineInLocalField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.TextSizeInEnglishField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.TextSizeInLocalField;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Field;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.PrintOptions;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.SizedField;

/**
 * Represents the ExchangeNotificationsMessage message from the RealTime protocol.
 *
 * <p>Transmitted with no predefined triggering event</p>
 */
public final class ExchangeNotificationsMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'S';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 154;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Exchange Notifications Message";

    /**
     * The headline of the notification in the English language
     */
    private final NotificationHeadlineInEnglishField notificationHeadlineInEnglish = new NotificationHeadlineInEnglishField();

    /**
     * The headline of the notification in the Local language
     */
    private final NotificationHeadlineInLocalField notificationHeadlineInLocal = new NotificationHeadlineInLocalField();

    /**
     * The size of the notification Text written in the English language
     */
    private final TextSizeInEnglishField textSizeInEnglish = new TextSizeInEnglishField();

    /**
     * The size of the notification Text written in the Local language
     */
    private final TextSizeInLocalField textSizeInLocal = new TextSizeInLocalField();

    /**
     * The notification Text written in the English language
     */
    private final SizedField englishNotificationText = new SizedField("EnglishNotificationText", true);

    /**
     * The notification Text written in the Local language
     */
    private final SizedField localNotificationText = new SizedField("LocalNotificationText", true);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(notificationHeadlineInEnglish, notificationHeadlineInLocal, textSizeInEnglish, textSizeInLocal, englishNotificationText, localNotificationText);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The headline of the notification in the English language
     *
     * @return the NotificationHeadlineInEnglish field
     */
    public NotificationHeadlineInEnglishField notificationHeadlineInEnglish() {
        return notificationHeadlineInEnglish;
    }

    /**
     * The headline of the notification in the Local language
     *
     * @return the NotificationHeadlineInLocal field
     */
    public NotificationHeadlineInLocalField notificationHeadlineInLocal() {
        return notificationHeadlineInLocal;
    }

    /**
     * The size of the notification Text written in the English language
     *
     * @return the TextSizeInEnglish field
     */
    public TextSizeInEnglishField textSizeInEnglish() {
        return textSizeInEnglish;
    }

    /**
     * The size of the notification Text written in the Local language
     *
     * @return the TextSizeInLocal field
     */
    public TextSizeInLocalField textSizeInLocal() {
        return textSizeInLocal;
    }

    /**
     * The notification Text written in the English language
     *
     * @return the EnglishNotificationText field
     */
    public SizedField englishNotificationText() {
        return englishNotificationText;
    }

    /**
     * The notification Text written in the Local language
     *
     * @return the LocalNotificationText field
     */
    public SizedField localNotificationText() {
        return localNotificationText;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + englishNotificationText.byteLength() + localNotificationText.byteLength();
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
        if (!notificationHeadlineInEnglish.parse(data, cursor)) {
            return false;
        }
        cursor += NotificationHeadlineInEnglishField.BYTE_LENGTH;
        if (!notificationHeadlineInLocal.parse(data, cursor)) {
            return false;
        }
        cursor += NotificationHeadlineInLocalField.BYTE_LENGTH;
        if (!textSizeInEnglish.parse(data, cursor)) {
            return false;
        }
        cursor += TextSizeInEnglishField.BYTE_LENGTH;
        if (!textSizeInLocal.parse(data, cursor)) {
            return false;
        }
        cursor += TextSizeInLocalField.BYTE_LENGTH;
        if (textSizeInEnglish.value() == null) {
            return false;
        }
        if (!englishNotificationText.parse(data, cursor, textSizeInEnglish.value(), end)) {
            return false;
        }
        cursor += englishNotificationText.byteLength();
        if (end - cursor < 0) {
            return false;
        }
        if (textSizeInLocal.value() == null) {
            return false;
        }
        if (!localNotificationText.parse(data, cursor, textSizeInLocal.value(), end)) {
            return false;
        }
        cursor += localNotificationText.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (englishNotificationText.byteLength() > 99999) {
            throw new IllegalStateException("englishNotificationText holds " + englishNotificationText.byteLength() + " bytes, more than its length field can state");
        }
        textSizeInEnglish.value((long) (englishNotificationText.byteLength()));
        if (localNotificationText.byteLength() > 99999) {
            throw new IllegalStateException("localNotificationText holds " + localNotificationText.byteLength() + " bytes, more than its length field can state");
        }
        textSizeInLocal.value((long) (localNotificationText.byteLength()));
        int cursor = offset;
        cursor = notificationHeadlineInEnglish.encode(data, cursor);
        cursor = notificationHeadlineInLocal.encode(data, cursor);
        cursor = textSizeInEnglish.encode(data, cursor);
        cursor = textSizeInLocal.encode(data, cursor);
        cursor = englishNotificationText.encode(data, cursor);
        cursor = localNotificationText.encode(data, cursor);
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
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (field != textSizeInEnglish && field != textSizeInLocal && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != textSizeInEnglish && field != textSizeInLocal && !field.isValid()) {
                return false;
            }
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
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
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
            case "NotificationHeadlineInEnglish" -> Optional.of(notificationHeadlineInEnglish);
            case "NotificationHeadlineInLocal" -> Optional.of(notificationHeadlineInLocal);
            case "TextSizeInEnglish" -> Optional.of(textSizeInEnglish);
            case "TextSizeInLocal" -> Optional.of(textSizeInLocal);
            case "EnglishNotificationText" -> Optional.of(englishNotificationText);
            case "LocalNotificationText" -> Optional.of(localNotificationText);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExchangeNotificationsMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof ExchangeNotificationsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
