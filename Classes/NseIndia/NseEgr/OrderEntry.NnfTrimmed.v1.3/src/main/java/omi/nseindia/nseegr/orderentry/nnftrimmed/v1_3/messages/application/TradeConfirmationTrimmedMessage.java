package omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.AccountNumField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.ActivityTimeField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.ActivityTypeField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.AlgoIdField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.BookTypeField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.BrokerIdField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.BuySellField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.DisclosedVolField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.DisclosedVolRemainingField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.FillNumberField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.FillPriceField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.FillQtyField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.LastActivityReferenceField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.LogTimeField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.OriginalVolField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.PanField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.PriceField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.ProClientField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.RemainingVolField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.ResponseOrderNumberField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.StOrderFlagsField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.TimeStamp1CharField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.TimeStampField2;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.TimestampField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.TraderNumField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.UserIdField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.VolFilledTodayField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.structs.SecInfo;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.Field;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.Message;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.PrintOptions;

/**
 * Represents the TradeConfirmationTrimmedMessage message from the OrderEntry protocol.
 *
 * <p>Trimmed trade confirmation, sent when an order of a trimmed book type trades</p>
 */
public final class TradeConfirmationTrimmedMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 190;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Confirmation Trimmed Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 128, 2, 138, 52 };

    /**
     * Time the message was logged, seconds from midnight January 1 1980
     */
    private final LogTimeField logTime = new LogTimeField();

    /**
     * Id of the user. Accepts only numbers; zero for a close out order
     */
    private final UserIdField userId = new UserIdField();

    /**
     * Time stamped at the matching engine in the trading system, in nanoseconds from 01-Jan-1980 00:00:00
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Time the message arrives at the trading system host
     */
    private final TimeStamp1CharField timeStamp1Char = new TimeStamp1CharField();

    /**
     * Order number the trading system assigned
     */
    private final ResponseOrderNumberField responseOrderNumber = new ResponseOrderNumberField();

    /**
     * Number of the machine the packet is coming from
     */
    private final TimeStampField2 timeStamp = new TimeStampField2();

    /**
     * Trading member Id
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * Id of the trader
     */
    private final TraderNumField traderNum = new TraderNumField();

    /**
     * Whether the order is a buy or a sell
     */
    private final BuySellField buySell = new BuySellField();

    /**
     * Trader account number for an order on behalf of a trader, or the broker code for a broker's own order
     */
    private final AccountNumField accountNum = new AccountNumField();

    /**
     * Quantity of the order when it was entered
     */
    private final OriginalVolField originalVol = new OriginalVolField();

    /**
     * Quantity to be disclosed to the market
     */
    private final DisclosedVolField disclosedVol = new DisclosedVolField();

    /**
     * Quantity remaining
     */
    private final RemainingVolField remainingVol = new RemainingVolField();

    /**
     * Disclosed volume remaining from the original disclosed volume after trades, zero when sent to the host
     */
    private final DisclosedVolRemainingField disclosedVolRemaining = new DisclosedVolRemainingField();

    /**
     * Price of the order, in paise
     */
    private final PriceField price = new PriceField();

    /**
     * Attributes of the order
     */
    private final StOrderFlagsField stOrderFlags = new StOrderFlagsField();

    /**
     * Number of the fill
     */
    private final FillNumberField fillNumber = new FillNumberField();

    /**
     * Quantity of the fill
     */
    private final FillQtyField fillQty = new FillQtyField();

    /**
     * Price of the fill, in paise
     */
    private final FillPriceField fillPrice = new FillPriceField();

    /**
     * Quantity filled today
     */
    private final VolFilledTodayField volFilledToday = new VolFilledTodayField();

    /**
     * Type of the activity
     */
    private final ActivityTypeField activityType = new ActivityTypeField();

    /**
     * Time of the activity, seconds from midnight January 1 1980
     */
    private final ActivityTimeField activityTime = new ActivityTimeField();

    /**
     * Type of order. BOARD_LOT_IN_TR (20000) must have BookType 1 or 11 or 12
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * Whether the order is a client's (1), the broker's own (2) or a warehousing order (4)
     */
    private final ProClientField proClient = new ProClientField();

    /**
     * Permanent Account Number or PAN_EXEMPT, mandatory for every order
     */
    private final PanField pan = new PanField();

    /**
     * Algo Id the exchange issued for an algorithmic order, zero for any other
     */
    private final AlgoIdField algoId = new AlgoIdField();

    /**
     * In a modification or cancellation request, the LastActivityReference received in the response to the last activity on the order (an entry, modification or trade confirmation); currently in nanoseconds
     */
    private final LastActivityReferenceField lastActivityReference = new LastActivityReferenceField();

    /**
     * SEC_INFO
     */
    private final SecInfo secInfo = new SecInfo();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(logTime), List.<Field>of(userId), List.<Field>of(timestampField), List.<Field>of(timeStamp1Char), List.<Field>of(responseOrderNumber), List.<Field>of(timeStamp), List.<Field>of(brokerId), List.<Field>of(traderNum), List.<Field>of(buySell), List.<Field>of(accountNum), List.<Field>of(originalVol), List.<Field>of(disclosedVol), List.<Field>of(remainingVol), List.<Field>of(disclosedVolRemaining), List.<Field>of(price), List.<Field>of(stOrderFlags), List.<Field>of(fillNumber), List.<Field>of(fillQty), List.<Field>of(fillPrice), List.<Field>of(volFilledToday), List.<Field>of(activityType), List.<Field>of(activityTime), secInfo.fields(), List.<Field>of(bookType), List.<Field>of(proClient), List.<Field>of(pan), List.<Field>of(algoId), List.<Field>of(lastActivityReference)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time the message was logged, seconds from midnight January 1 1980
     *
     * @return the LogTime field
     */
    public LogTimeField logTime() {
        return logTime;
    }

    /**
     * Id of the user. Accepts only numbers; zero for a close out order
     *
     * @return the UserId field
     */
    public UserIdField userId() {
        return userId;
    }

    /**
     * Time stamped at the matching engine in the trading system, in nanoseconds from 01-Jan-1980 00:00:00
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Time the message arrives at the trading system host
     *
     * @return the TimeStamp1Char field
     */
    public TimeStamp1CharField timeStamp1Char() {
        return timeStamp1Char;
    }

    /**
     * Order number the trading system assigned
     *
     * @return the ResponseOrderNumber field
     */
    public ResponseOrderNumberField responseOrderNumber() {
        return responseOrderNumber;
    }

    /**
     * Number of the machine the packet is coming from
     *
     * @return the TimeStamp field
     */
    public TimeStampField2 timeStamp() {
        return timeStamp;
    }

    /**
     * Trading member Id
     *
     * @return the BrokerId field
     */
    public BrokerIdField brokerId() {
        return brokerId;
    }

    /**
     * Id of the trader
     *
     * @return the TraderNum field
     */
    public TraderNumField traderNum() {
        return traderNum;
    }

    /**
     * Whether the order is a buy or a sell
     *
     * @return the BuySell field
     */
    public BuySellField buySell() {
        return buySell;
    }

    /**
     * Trader account number for an order on behalf of a trader, or the broker code for a broker's own order
     *
     * @return the AccountNum field
     */
    public AccountNumField accountNum() {
        return accountNum;
    }

    /**
     * Quantity of the order when it was entered
     *
     * @return the OriginalVol field
     */
    public OriginalVolField originalVol() {
        return originalVol;
    }

    /**
     * Quantity to be disclosed to the market
     *
     * @return the DisclosedVol field
     */
    public DisclosedVolField disclosedVol() {
        return disclosedVol;
    }

    /**
     * Quantity remaining
     *
     * @return the RemainingVol field
     */
    public RemainingVolField remainingVol() {
        return remainingVol;
    }

    /**
     * Disclosed volume remaining from the original disclosed volume after trades, zero when sent to the host
     *
     * @return the DisclosedVolRemaining field
     */
    public DisclosedVolRemainingField disclosedVolRemaining() {
        return disclosedVolRemaining;
    }

    /**
     * Price of the order, in paise
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Attributes of the order
     *
     * @return the StOrderFlags field
     */
    public StOrderFlagsField stOrderFlags() {
        return stOrderFlags;
    }

    /**
     * Number of the fill
     *
     * @return the FillNumber field
     */
    public FillNumberField fillNumber() {
        return fillNumber;
    }

    /**
     * Quantity of the fill
     *
     * @return the FillQty field
     */
    public FillQtyField fillQty() {
        return fillQty;
    }

    /**
     * Price of the fill, in paise
     *
     * @return the FillPrice field
     */
    public FillPriceField fillPrice() {
        return fillPrice;
    }

    /**
     * Quantity filled today
     *
     * @return the VolFilledToday field
     */
    public VolFilledTodayField volFilledToday() {
        return volFilledToday;
    }

    /**
     * Type of the activity
     *
     * @return the ActivityType field
     */
    public ActivityTypeField activityType() {
        return activityType;
    }

    /**
     * Time of the activity, seconds from midnight January 1 1980
     *
     * @return the ActivityTime field
     */
    public ActivityTimeField activityTime() {
        return activityTime;
    }

    /**
     * Type of order. BOARD_LOT_IN_TR (20000) must have BookType 1 or 11 or 12
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
    }

    /**
     * Whether the order is a client's (1), the broker's own (2) or a warehousing order (4)
     *
     * @return the ProClient field
     */
    public ProClientField proClient() {
        return proClient;
    }

    /**
     * Permanent Account Number or PAN_EXEMPT, mandatory for every order
     *
     * @return the Pan field
     */
    public PanField pan() {
        return pan;
    }

    /**
     * Algo Id the exchange issued for an algorithmic order, zero for any other
     *
     * @return the AlgoId field
     */
    public AlgoIdField algoId() {
        return algoId;
    }

    /**
     * In a modification or cancellation request, the LastActivityReference received in the response to the last activity on the order (an entry, modification or trade confirmation); currently in nanoseconds
     *
     * @return the LastActivityReference field
     */
    public LastActivityReferenceField lastActivityReference() {
        return lastActivityReference;
    }

    /**
     * SEC_INFO
     *
     * @return the SecInfo record
     */
    public SecInfo secInfo() {
        return secInfo;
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
        if (!logTime.parse(data, cursor)) {
            return false;
        }
        cursor += LogTimeField.BYTE_LENGTH;
        if (!userId.parse(data, cursor)) {
            return false;
        }
        cursor += UserIdField.BYTE_LENGTH;
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!timeStamp1Char.parse(data, cursor)) {
            return false;
        }
        cursor += TimeStamp1CharField.BYTE_LENGTH;
        if (!responseOrderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ResponseOrderNumberField.BYTE_LENGTH;
        if (!timeStamp.parse(data, cursor)) {
            return false;
        }
        cursor += TimeStampField2.BYTE_LENGTH;
        if (!brokerId.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerIdField.BYTE_LENGTH;
        if (!traderNum.parse(data, cursor)) {
            return false;
        }
        cursor += TraderNumField.BYTE_LENGTH;
        if (!buySell.parse(data, cursor)) {
            return false;
        }
        cursor += BuySellField.BYTE_LENGTH;
        if (!accountNum.parse(data, cursor)) {
            return false;
        }
        cursor += AccountNumField.BYTE_LENGTH;
        if (!originalVol.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalVolField.BYTE_LENGTH;
        if (!disclosedVol.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolField.BYTE_LENGTH;
        if (!remainingVol.parse(data, cursor)) {
            return false;
        }
        cursor += RemainingVolField.BYTE_LENGTH;
        if (!disclosedVolRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolRemainingField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!stOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += StOrderFlagsField.BYTE_LENGTH;
        if (!fillNumber.parse(data, cursor)) {
            return false;
        }
        cursor += FillNumberField.BYTE_LENGTH;
        if (!fillQty.parse(data, cursor)) {
            return false;
        }
        cursor += FillQtyField.BYTE_LENGTH;
        if (!fillPrice.parse(data, cursor)) {
            return false;
        }
        cursor += FillPriceField.BYTE_LENGTH;
        if (!volFilledToday.parse(data, cursor)) {
            return false;
        }
        cursor += VolFilledTodayField.BYTE_LENGTH;
        if (!activityType.parse(data, cursor)) {
            return false;
        }
        cursor += ActivityTypeField.BYTE_LENGTH;
        if (!activityTime.parse(data, cursor)) {
            return false;
        }
        cursor += ActivityTimeField.BYTE_LENGTH;
        if (!secInfo.parseFrom(data, cursor, end - 80)) {
            return false;
        }
        cursor += secInfo.byteLength();
        if (!bookType.parse(data, cursor)) {
            return false;
        }
        cursor += BookTypeField.BYTE_LENGTH;
        if (!proClient.parse(data, cursor)) {
            return false;
        }
        cursor += ProClientField.BYTE_LENGTH;
        if (!pan.parse(data, cursor)) {
            return false;
        }
        cursor += PanField.BYTE_LENGTH;
        if (!algoId.parse(data, cursor)) {
            return false;
        }
        cursor += AlgoIdField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!lastActivityReference.parse(data, cursor)) {
            return false;
        }
        cursor += LastActivityReferenceField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = logTime.encode(data, cursor);
        cursor = userId.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = timeStamp1Char.encode(data, cursor);
        cursor = responseOrderNumber.encode(data, cursor);
        cursor = timeStamp.encode(data, cursor);
        cursor = brokerId.encode(data, cursor);
        cursor = traderNum.encode(data, cursor);
        cursor = buySell.encode(data, cursor);
        cursor = accountNum.encode(data, cursor);
        cursor = originalVol.encode(data, cursor);
        cursor = disclosedVol.encode(data, cursor);
        cursor = remainingVol.encode(data, cursor);
        cursor = disclosedVolRemaining.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = stOrderFlags.encode(data, cursor);
        cursor = fillNumber.encode(data, cursor);
        cursor = fillQty.encode(data, cursor);
        cursor = fillPrice.encode(data, cursor);
        cursor = volFilledToday.encode(data, cursor);
        cursor = activityType.encode(data, cursor);
        cursor = activityTime.encode(data, cursor);
        cursor = secInfo.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = proClient.encode(data, cursor);
        cursor = pan.encode(data, cursor);
        cursor = algoId.encode(data, cursor);
        if (buffer != null && buffer.length >= 130) {
            System.arraycopy(buffer, 128, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = lastActivityReference.encode(data, cursor);
        if (buffer != null && buffer.length >= 190) {
            System.arraycopy(buffer, 138, data, cursor, 52); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 52, (byte) 0); // padding
        }
        cursor += 52;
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
        secInfo.clear();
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
            case "LogTime" -> Optional.of(logTime);
            case "UserId" -> Optional.of(userId);
            case "Timestamp" -> Optional.of(timestampField);
            case "TimeStamp1Char" -> Optional.of(timeStamp1Char);
            case "ResponseOrderNumber" -> Optional.of(responseOrderNumber);
            case "TimeStamp" -> Optional.of(timeStamp);
            case "BrokerId" -> Optional.of(brokerId);
            case "TraderNum" -> Optional.of(traderNum);
            case "BuySell" -> Optional.of(buySell);
            case "AccountNum" -> Optional.of(accountNum);
            case "OriginalVol" -> Optional.of(originalVol);
            case "DisclosedVol" -> Optional.of(disclosedVol);
            case "RemainingVol" -> Optional.of(remainingVol);
            case "DisclosedVolRemaining" -> Optional.of(disclosedVolRemaining);
            case "Price" -> Optional.of(price);
            case "StOrderFlags" -> Optional.of(stOrderFlags);
            case "FillNumber" -> Optional.of(fillNumber);
            case "FillQty" -> Optional.of(fillQty);
            case "FillPrice" -> Optional.of(fillPrice);
            case "VolFilledToday" -> Optional.of(volFilledToday);
            case "ActivityType" -> Optional.of(activityType);
            case "ActivityTime" -> Optional.of(activityTime);
            case "BookType" -> Optional.of(bookType);
            case "ProClient" -> Optional.of(proClient);
            case "Pan" -> Optional.of(pan);
            case "AlgoId" -> Optional.of(algoId);
            case "LastActivityReference" -> Optional.of(lastActivityReference);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeConfirmationTrimmedMessage message)) {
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
        if (!(other instanceof TradeConfirmationTrimmedMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
