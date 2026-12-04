package omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AuctionIdOptionalField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AuctionPriceField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AuctionQuantityField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.GroupField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.InstrumentOptionalField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.QualifiedQuantityField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.QuotePriceField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.QuoteQuantityField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.TraderIdField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.VerbField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Field;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.PrintOptions;

/**
 * Represents the QualityMarketMakerNotification message from the SolaOrderEntry protocol.
 */
public final class QualityMarketMakerNotification implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 65;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Quality Market Maker Notification";

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     */
    private final GroupField group = new GroupField();

    /**
     * Instrument identification within a Group
     */
    private final InstrumentOptionalField instrumentOptional = new InstrumentOptionalField();

    /**
     * Identifies the trader 4 first characters: Firm Identifier 4 Last characters: Trader Identifier
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Identifies the number of an auction (Improvement Phase). It is a sequential number which is unique per Instrument and per Trading Day. Current Auction identifier if the trade occurred during an auction.
     */
    private final AuctionIdOptionalField auctionIdOptional = new AuctionIdOptionalField();

    /**
     * Identifies an order/quote side B: Buy S: Sell
     */
    private final VerbField verb = new VerbField();

    /**
     * Number of contracts or shares
     */
    private final AuctionQuantityField auctionQuantity = new AuctionQuantityField();

    /**
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final AuctionPriceField auctionPrice = new AuctionPriceField();

    /**
     * Number of contracts or shares
     */
    private final QuoteQuantityField quoteQuantity = new QuoteQuantityField();

    /**
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final QuotePriceField quotePrice = new QuotePriceField();

    /**
     * Number of contracts or shares
     */
    private final QualifiedQuantityField qualifiedQuantity = new QualifiedQuantityField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(group, instrumentOptional, traderId, auctionIdOptional, verb, auctionQuantity, auctionPrice, quoteQuantity, quotePrice, qualifiedQuantity);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Instrument identification within a Group
     *
     * @return the InstrumentOptional field
     */
    public InstrumentOptionalField instrumentOptional() {
        return instrumentOptional;
    }

    /**
     * Identifies the trader 4 first characters: Firm Identifier 4 Last characters: Trader Identifier
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
    }

    /**
     * Identifies the number of an auction (Improvement Phase). It is a sequential number which is unique per Instrument and per Trading Day. Current Auction identifier if the trade occurred during an auction.
     *
     * @return the AuctionIdOptional field
     */
    public AuctionIdOptionalField auctionIdOptional() {
        return auctionIdOptional;
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the Verb field
     */
    public VerbField verb() {
        return verb;
    }

    /**
     * Number of contracts or shares
     *
     * @return the AuctionQuantity field
     */
    public AuctionQuantityField auctionQuantity() {
        return auctionQuantity;
    }

    /**
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the AuctionPrice field
     */
    public AuctionPriceField auctionPrice() {
        return auctionPrice;
    }

    /**
     * Number of contracts or shares
     *
     * @return the QuoteQuantity field
     */
    public QuoteQuantityField quoteQuantity() {
        return quoteQuantity;
    }

    /**
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the QuotePrice field
     */
    public QuotePriceField quotePrice() {
        return quotePrice;
    }

    /**
     * Number of contracts or shares
     *
     * @return the QualifiedQuantity field
     */
    public QualifiedQuantityField qualifiedQuantity() {
        return qualifiedQuantity;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!instrumentOptional.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentOptionalField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!auctionIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionIdOptionalField.BYTE_LENGTH;
        if (!verb.parse(data, cursor)) {
            return false;
        }
        cursor += VerbField.BYTE_LENGTH;
        if (!auctionQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionQuantityField.BYTE_LENGTH;
        if (!auctionPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionPriceField.BYTE_LENGTH;
        if (!quoteQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteQuantityField.BYTE_LENGTH;
        if (!quotePrice.parse(data, cursor)) {
            return false;
        }
        cursor += QuotePriceField.BYTE_LENGTH;
        return qualifiedQuantity.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = group.encode(data, cursor);
        cursor = instrumentOptional.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = auctionIdOptional.encode(data, cursor);
        cursor = verb.encode(data, cursor);
        cursor = auctionQuantity.encode(data, cursor);
        cursor = auctionPrice.encode(data, cursor);
        cursor = quoteQuantity.encode(data, cursor);
        cursor = quotePrice.encode(data, cursor);
        cursor = qualifiedQuantity.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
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
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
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
            case "Group" -> Optional.of(group);
            case "InstrumentOptional" -> Optional.of(instrumentOptional);
            case "TraderId" -> Optional.of(traderId);
            case "AuctionIdOptional" -> Optional.of(auctionIdOptional);
            case "Verb" -> Optional.of(verb);
            case "AuctionQuantity" -> Optional.of(auctionQuantity);
            case "AuctionPrice" -> Optional.of(auctionPrice);
            case "QuoteQuantity" -> Optional.of(quoteQuantity);
            case "QuotePrice" -> Optional.of(quotePrice);
            case "QualifiedQuantity" -> Optional.of(qualifiedQuantity);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof QualityMarketMakerNotification message)) {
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
        if (!(other instanceof QualityMarketMakerNotification message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
