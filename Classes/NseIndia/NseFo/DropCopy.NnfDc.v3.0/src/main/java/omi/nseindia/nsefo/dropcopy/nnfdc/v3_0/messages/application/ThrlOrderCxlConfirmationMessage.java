package omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.AccountNumberField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.ActivityTimeInNanosField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.AlgoIdField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.BookTypeField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.BuySellField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.NnfFieldField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.OpenCloseField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.OrderNumberField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.PanField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.PriceDiffField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.ProClientField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.ReasonCodeField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.ReferenceIdField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.SegmentCharField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.SettlorField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.StOrderFlagsField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.TokenField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.TotalVolRemainingField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.TraderIdField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.fields.VolumeField;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.structs.MsSpdLegInfoLeg2;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.structs.MsSpdLegInfoLeg3;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Field;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Message;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.PrintOptions;

/**
 * Represents the ThrlOrderCxlConfirmationMessage message from the DropCopy protocol.
 *
 * <p>Confirms a three leg order cancellation</p>
 */
public final class ThrlOrderCxlConfirmationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 132;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Thrl Order Cxl Confirmation Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 73, 1, 113, 1, 131, 1 };

    /**
     * Contract descriptor of the contract, which is what the validations are done on
     */
    private final TokenField token = new TokenField();

    /**
     * Order number of the first leg
     */
    private final OrderNumberField orderNumber = new OrderNumberField();

    /**
     * Regular lot order or special terms order
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * Whether the first leg is a buy or a sell
     */
    private final BuySellField buySell = new BuySellField();

    /**
     * Total quantity remaining from the original quantity after trades
     */
    private final TotalVolRemainingField totalVolRemaining = new TotalVolRemainingField();

    /**
     * Quantity for which the order is placed, in multiples of the regular lot
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Terms attached to the order
     */
    private final StOrderFlagsField stOrderFlags = new StOrderFlagsField();

    /**
     * User Id
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Fifteen digit unique identifier for the product, populated only on Trade Confirmation
     */
    private final NnfFieldField nnfField = new NnfFieldField();

    /**
     * Algo Id issued by the exchange, zero for a non algo order
     */
    private final AlgoIdField algoId = new AlgoIdField();

    /**
     * Activity time in nanoseconds
     */
    private final ActivityTimeInNanosField activityTimeInNanos = new ActivityTimeInNanosField();

    /**
     * Permanent Account Number
     */
    private final PanField pan = new PanField();

    /**
     * Trader account number, blank for a broker's own order
     */
    private final AccountNumberField accountNumber = new AccountNumberField();

    /**
     * Whether the order is entered on behalf of a client or the broker
     */
    private final ProClientField proClient = new ProClientField();

    /**
     * Business segment the order belongs to
     */
    private final SegmentCharField segmentChar = new SegmentCharField();

    /**
     * Open or close order indicator
     */
    private final OpenCloseField openClose = new OpenCloseField();

    /**
     * Participant responsible for settling the trades through the custodian, blank for a broker's own order
     */
    private final SettlorField settlor = new SettlorField();

    /**
     * Difference between the prices at which leg two and leg one should trade, used for a spread order only
     */
    private final PriceDiffField priceDiff = new PriceDiffField();

    /**
     * Echoed back as received in the respective order packet's ReferenceId
     */
    private final ReferenceIdField referenceId = new ReferenceIdField();

    /**
     * Reason code for the give up packets
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * MS_SPD_LEG_INFO Leg 2
     */
    private final MsSpdLegInfoLeg2 msSpdLegInfoLeg2 = new MsSpdLegInfoLeg2();

    /**
     * MS_SPD_LEG_INFO Leg 3
     */
    private final MsSpdLegInfoLeg3 msSpdLegInfoLeg3 = new MsSpdLegInfoLeg3();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(token), List.<Field>of(orderNumber), List.<Field>of(bookType), List.<Field>of(buySell), List.<Field>of(totalVolRemaining), List.<Field>of(volume), List.<Field>of(stOrderFlags), List.<Field>of(traderId), List.<Field>of(nnfField), List.<Field>of(algoId), List.<Field>of(activityTimeInNanos), List.<Field>of(pan), List.<Field>of(accountNumber), List.<Field>of(proClient), List.<Field>of(segmentChar), List.<Field>of(openClose), List.<Field>of(settlor), List.<Field>of(priceDiff), List.<Field>of(referenceId), List.<Field>of(reasonCode), msSpdLegInfoLeg2.fields(), msSpdLegInfoLeg3.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Contract descriptor of the contract, which is what the validations are done on
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Order number of the first leg
     *
     * @return the OrderNumber field
     */
    public OrderNumberField orderNumber() {
        return orderNumber;
    }

    /**
     * Regular lot order or special terms order
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
    }

    /**
     * Whether the first leg is a buy or a sell
     *
     * @return the BuySell field
     */
    public BuySellField buySell() {
        return buySell;
    }

    /**
     * Total quantity remaining from the original quantity after trades
     *
     * @return the TotalVolRemaining field
     */
    public TotalVolRemainingField totalVolRemaining() {
        return totalVolRemaining;
    }

    /**
     * Quantity for which the order is placed, in multiples of the regular lot
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Terms attached to the order
     *
     * @return the StOrderFlags field
     */
    public StOrderFlagsField stOrderFlags() {
        return stOrderFlags;
    }

    /**
     * User Id
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
    }

    /**
     * Fifteen digit unique identifier for the product, populated only on Trade Confirmation
     *
     * @return the NnfField field
     */
    public NnfFieldField nnfField() {
        return nnfField;
    }

    /**
     * Algo Id issued by the exchange, zero for a non algo order
     *
     * @return the AlgoId field
     */
    public AlgoIdField algoId() {
        return algoId;
    }

    /**
     * Activity time in nanoseconds
     *
     * @return the ActivityTimeInNanos field
     */
    public ActivityTimeInNanosField activityTimeInNanos() {
        return activityTimeInNanos;
    }

    /**
     * Permanent Account Number
     *
     * @return the Pan field
     */
    public PanField pan() {
        return pan;
    }

    /**
     * Trader account number, blank for a broker's own order
     *
     * @return the AccountNumber field
     */
    public AccountNumberField accountNumber() {
        return accountNumber;
    }

    /**
     * Whether the order is entered on behalf of a client or the broker
     *
     * @return the ProClient field
     */
    public ProClientField proClient() {
        return proClient;
    }

    /**
     * Business segment the order belongs to
     *
     * @return the SegmentChar field
     */
    public SegmentCharField segmentChar() {
        return segmentChar;
    }

    /**
     * Open or close order indicator
     *
     * @return the OpenClose field
     */
    public OpenCloseField openClose() {
        return openClose;
    }

    /**
     * Participant responsible for settling the trades through the custodian, blank for a broker's own order
     *
     * @return the Settlor field
     */
    public SettlorField settlor() {
        return settlor;
    }

    /**
     * Difference between the prices at which leg two and leg one should trade, used for a spread order only
     *
     * @return the PriceDiff field
     */
    public PriceDiffField priceDiff() {
        return priceDiff;
    }

    /**
     * Echoed back as received in the respective order packet's ReferenceId
     *
     * @return the ReferenceId field
     */
    public ReferenceIdField referenceId() {
        return referenceId;
    }

    /**
     * Reason code for the give up packets
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
    }

    /**
     * MS_SPD_LEG_INFO Leg 2
     *
     * @return the MsSpdLegInfoLeg2 record
     */
    public MsSpdLegInfoLeg2 msSpdLegInfoLeg2() {
        return msSpdLegInfoLeg2;
    }

    /**
     * MS_SPD_LEG_INFO Leg 3
     *
     * @return the MsSpdLegInfoLeg3 record
     */
    public MsSpdLegInfoLeg3 msSpdLegInfoLeg3() {
        return msSpdLegInfoLeg3;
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
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!orderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += OrderNumberField.BYTE_LENGTH;
        if (!bookType.parse(data, cursor)) {
            return false;
        }
        cursor += BookTypeField.BYTE_LENGTH;
        if (!buySell.parse(data, cursor)) {
            return false;
        }
        cursor += BuySellField.BYTE_LENGTH;
        if (!totalVolRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolRemainingField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!stOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += StOrderFlagsField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!nnfField.parse(data, cursor)) {
            return false;
        }
        cursor += NnfFieldField.BYTE_LENGTH;
        if (!algoId.parse(data, cursor)) {
            return false;
        }
        cursor += AlgoIdField.BYTE_LENGTH;
        if (!activityTimeInNanos.parse(data, cursor)) {
            return false;
        }
        cursor += ActivityTimeInNanosField.BYTE_LENGTH;
        if (!pan.parse(data, cursor)) {
            return false;
        }
        cursor += PanField.BYTE_LENGTH;
        if (!accountNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AccountNumberField.BYTE_LENGTH;
        if (!proClient.parse(data, cursor)) {
            return false;
        }
        cursor += ProClientField.BYTE_LENGTH;
        if (!segmentChar.parse(data, cursor)) {
            return false;
        }
        cursor += SegmentCharField.BYTE_LENGTH;
        if (!openClose.parse(data, cursor)) {
            return false;
        }
        cursor += OpenCloseField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!settlor.parse(data, cursor)) {
            return false;
        }
        cursor += SettlorField.BYTE_LENGTH;
        if (!priceDiff.parse(data, cursor)) {
            return false;
        }
        cursor += PriceDiffField.BYTE_LENGTH;
        if (!referenceId.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceIdField.BYTE_LENGTH;
        if (!reasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonCodeField.BYTE_LENGTH;
        if (!msSpdLegInfoLeg2.parseFrom(data, cursor, end - 18)) {
            return false;
        }
        cursor += msSpdLegInfoLeg2.byteLength();
        return msSpdLegInfoLeg3.parseFrom(data, cursor, end);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = orderNumber.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = buySell.encode(data, cursor);
        cursor = totalVolRemaining.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = stOrderFlags.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = nnfField.encode(data, cursor);
        cursor = algoId.encode(data, cursor);
        cursor = activityTimeInNanos.encode(data, cursor);
        cursor = pan.encode(data, cursor);
        cursor = accountNumber.encode(data, cursor);
        cursor = proClient.encode(data, cursor);
        cursor = segmentChar.encode(data, cursor);
        cursor = openClose.encode(data, cursor);
        if (buffer != null && buffer.length >= 74) {
            System.arraycopy(buffer, 73, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = settlor.encode(data, cursor);
        cursor = priceDiff.encode(data, cursor);
        cursor = referenceId.encode(data, cursor);
        cursor = reasonCode.encode(data, cursor);
        cursor = msSpdLegInfoLeg2.encode(data, cursor);
        cursor = msSpdLegInfoLeg3.encode(data, cursor);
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
        msSpdLegInfoLeg2.clear();
        msSpdLegInfoLeg3.clear();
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
            case "Token" -> Optional.of(token);
            case "OrderNumber" -> Optional.of(orderNumber);
            case "BookType" -> Optional.of(bookType);
            case "BuySell" -> Optional.of(buySell);
            case "TotalVolRemaining" -> Optional.of(totalVolRemaining);
            case "Volume" -> Optional.of(volume);
            case "StOrderFlags" -> Optional.of(stOrderFlags);
            case "TraderId" -> Optional.of(traderId);
            case "NnfField" -> Optional.of(nnfField);
            case "AlgoId" -> Optional.of(algoId);
            case "ActivityTimeInNanos" -> Optional.of(activityTimeInNanos);
            case "Pan" -> Optional.of(pan);
            case "AccountNumber" -> Optional.of(accountNumber);
            case "ProClient" -> Optional.of(proClient);
            case "SegmentChar" -> Optional.of(segmentChar);
            case "OpenClose" -> Optional.of(openClose);
            case "Settlor" -> Optional.of(settlor);
            case "PriceDiff" -> Optional.of(priceDiff);
            case "ReferenceId" -> Optional.of(referenceId);
            case "ReasonCode" -> Optional.of(reasonCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ThrlOrderCxlConfirmationMessage message)) {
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
        if (!(other instanceof ThrlOrderCxlConfirmationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
