package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.CallPutCodeField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.ExpirationDayField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.ExpirationMonthField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.ExpirationYearField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.GroupField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.InstrumentIdField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.OptionTypeField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.PostingActionField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.ProductIdField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.RootSymbolField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.StrikePriceField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.TickIncrementIndicatorField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.UnderlyingSymbolField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.UniqueGroupIdField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Field;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.PrintOptions;

/**
 * Represents the NonFlexOptionInstrumentMessage message from the BinaryRetransmission protocol.
 *
 * <p>Non-FLEX Option Instrument</p>
 */
public final class NonFlexOptionInstrumentMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u0014';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Non Flex Option Instrument Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 45, 11 };

    /**
     * System-wide unique identifier for the instrument
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * System-wide unique identifier of an Option Group related to an Underlying
     */
    private final UniqueGroupIdField uniqueGroupId = new UniqueGroupIdField();

    /**
     * Group identification within the Trading Slice
     */
    private final GroupField group = new GroupField();

    /**
     * Exchange code Identifying the instrument
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Root symbol of the Standard or Adjusted series Option / FLEX Option
     */
    private final RootSymbolField rootSymbol = new RootSymbolField();

    /**
     * Year of instrument expiration
     */
    private final ExpirationYearField expirationYear = new ExpirationYearField();

    /**
     * Month of instrument expiration from 01 to 12.
     */
    private final ExpirationMonthField expirationMonth = new ExpirationMonthField();

    /**
     * Day of instrument expiration from 01 to 31.
     */
    private final ExpirationDayField expirationDay = new ExpirationDayField();

    /**
     * Call Put Code
     */
    private final CallPutCodeField callPutCode = new CallPutCodeField();

    /**
     * Option Type
     */
    private final OptionTypeField optionType = new OptionTypeField();

    /**
     * Strike Price of the Option
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Underlying symbol represented by the Root Symbol of the option
     */
    private final UnderlyingSymbolField underlyingSymbol = new UnderlyingSymbolField();

    /**
     * Defined in Tick Table (refer to Section 5.1)
     */
    private final TickIncrementIndicatorField tickIncrementIndicator = new TickIncrementIndicatorField();

    /**
     * Posting Action
     */
    private final PostingActionField postingAction = new PostingActionField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(productId, uniqueGroupId, group, instrumentId, rootSymbol, expirationYear, expirationMonth, expirationDay, callPutCode, optionType, strikePrice, underlyingSymbol, tickIncrementIndicator, postingAction);

    private byte[] buffer;

    private boolean decoded;

    /**
     * System-wide unique identifier for the instrument
     *
     * @return the ProductId field
     */
    public ProductIdField productId() {
        return productId;
    }

    /**
     * System-wide unique identifier of an Option Group related to an Underlying
     *
     * @return the UniqueGroupId field
     */
    public UniqueGroupIdField uniqueGroupId() {
        return uniqueGroupId;
    }

    /**
     * Group identification within the Trading Slice
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Exchange code Identifying the instrument
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Root symbol of the Standard or Adjusted series Option / FLEX Option
     *
     * @return the RootSymbol field
     */
    public RootSymbolField rootSymbol() {
        return rootSymbol;
    }

    /**
     * Year of instrument expiration
     *
     * @return the ExpirationYear field
     */
    public ExpirationYearField expirationYear() {
        return expirationYear;
    }

    /**
     * Month of instrument expiration from 01 to 12.
     *
     * @return the ExpirationMonth field
     */
    public ExpirationMonthField expirationMonth() {
        return expirationMonth;
    }

    /**
     * Day of instrument expiration from 01 to 31.
     *
     * @return the ExpirationDay field
     */
    public ExpirationDayField expirationDay() {
        return expirationDay;
    }

    /**
     * Call Put Code
     *
     * @return the CallPutCode field
     */
    public CallPutCodeField callPutCode() {
        return callPutCode;
    }

    /**
     * Option Type
     *
     * @return the OptionType field
     */
    public OptionTypeField optionType() {
        return optionType;
    }

    /**
     * Strike Price of the Option
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * Underlying symbol represented by the Root Symbol of the option
     *
     * @return the UnderlyingSymbol field
     */
    public UnderlyingSymbolField underlyingSymbol() {
        return underlyingSymbol;
    }

    /**
     * Defined in Tick Table (refer to Section 5.1)
     *
     * @return the TickIncrementIndicator field
     */
    public TickIncrementIndicatorField tickIncrementIndicator() {
        return tickIncrementIndicator;
    }

    /**
     * Posting Action
     *
     * @return the PostingAction field
     */
    public PostingActionField postingAction() {
        return postingAction;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        return PADDING.clone();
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
        if (!productId.parse(data, cursor)) {
            return false;
        }
        cursor += ProductIdField.BYTE_LENGTH;
        if (!uniqueGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += UniqueGroupIdField.BYTE_LENGTH;
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!rootSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += RootSymbolField.BYTE_LENGTH;
        if (!expirationYear.parse(data, cursor)) {
            return false;
        }
        cursor += ExpirationYearField.BYTE_LENGTH;
        if (!expirationMonth.parse(data, cursor)) {
            return false;
        }
        cursor += ExpirationMonthField.BYTE_LENGTH;
        if (!expirationDay.parse(data, cursor)) {
            return false;
        }
        cursor += ExpirationDayField.BYTE_LENGTH;
        if (!callPutCode.parse(data, cursor)) {
            return false;
        }
        cursor += CallPutCodeField.BYTE_LENGTH;
        if (!optionType.parse(data, cursor)) {
            return false;
        }
        cursor += OptionTypeField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!underlyingSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSymbolField.BYTE_LENGTH;
        if (!tickIncrementIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += TickIncrementIndicatorField.BYTE_LENGTH;
        if (!postingAction.parse(data, cursor)) {
            return false;
        }
        cursor += PostingActionField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = productId.encode(data, cursor);
        cursor = uniqueGroupId.encode(data, cursor);
        cursor = group.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = rootSymbol.encode(data, cursor);
        cursor = expirationYear.encode(data, cursor);
        cursor = expirationMonth.encode(data, cursor);
        cursor = expirationDay.encode(data, cursor);
        cursor = callPutCode.encode(data, cursor);
        cursor = optionType.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = underlyingSymbol.encode(data, cursor);
        cursor = tickIncrementIndicator.encode(data, cursor);
        cursor = postingAction.encode(data, cursor);
        if (buffer != null && buffer.length >= 56) {
            System.arraycopy(buffer, 45, data, cursor, 11); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 11, (byte) 0); // padding
        }
        cursor += 11;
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
            case "ProductId" -> Optional.of(productId);
            case "UniqueGroupId" -> Optional.of(uniqueGroupId);
            case "Group" -> Optional.of(group);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "RootSymbol" -> Optional.of(rootSymbol);
            case "ExpirationYear" -> Optional.of(expirationYear);
            case "ExpirationMonth" -> Optional.of(expirationMonth);
            case "ExpirationDay" -> Optional.of(expirationDay);
            case "CallPutCode" -> Optional.of(callPutCode);
            case "OptionType" -> Optional.of(optionType);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "UnderlyingSymbol" -> Optional.of(underlyingSymbol);
            case "TickIncrementIndicator" -> Optional.of(tickIncrementIndicator);
            case "PostingAction" -> Optional.of(postingAction);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof NonFlexOptionInstrumentMessage message)) {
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
        if (!(other instanceof NonFlexOptionInstrumentMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
