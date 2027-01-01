package omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.AccountNumberField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.AlgoIdField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.BookTypeField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.BranchIdField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.BrokerIdField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.BuySellField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.DisclosedVolField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.DisclosedVolRemainingField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.EntryDateTimeField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.ErrorCodeField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.LastActivityReferenceField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.LastModifiedField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.LogTimeField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.ModifiedCancelledByField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.NnfFieldField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.OrderNumberField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.PanField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.PriceField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.ProClientField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.ReasonCodeField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.SecondUserIdField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.SettlementTypeField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.SettlorField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.StOrderFlagsField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.SuspendedField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.TimeStamp1Field;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.TimeStamp2Field;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.TimestampField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.TotalVolRemainingField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.TransactionIdField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.UserIdField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.VolumeField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields.VolumeFilledTodayField;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.structs.SecInfo;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.Field;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.Message;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.PrintOptions;

/**
 * Represents the OrderModifyCancelResponseTrimmedMessage message from the OrderEntry protocol.
 *
 * <p>Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error</p>
 */
public final class OrderModifyCancelResponseTrimmedMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 214;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Modify Cancel Response Trimmed Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 152, 2, 162, 52 };

    /**
     * Time the message was logged, seconds from midnight January 1 1980
     */
    private final LogTimeField logTime = new LogTimeField();

    /**
     * Id of the user. Accepts only numbers; zero for a close out order
     */
    private final UserIdField userId = new UserIdField();

    /**
     * Type of error, zero while sending to the host
     */
    private final ErrorCodeField errorCode = new ErrorCodeField();

    /**
     * Time the message arrives at the trading system host
     */
    private final TimeStamp1Field timeStamp1 = new TimeStamp1Field();

    /**
     * Number of the machine the packet is coming from
     */
    private final TimeStamp2Field timeStamp2 = new TimeStamp2Field();

    /**
     * Who modified or cancelled the order: 'T' Trader, 'B' Branch Manager, 'M' Corporate Manager or 'C' Exchange
     */
    private final ModifiedCancelledByField modifiedCancelledBy = new ModifiedCancelledByField();

    /**
     * Reason an order request was rejected or an order frozen, zero when sent to the host
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * Order number the trading system assigned
     */
    private final OrderNumberField orderNumber = new OrderNumberField();

    /**
     * Trader account number for an order on behalf of a trader, or the broker code for a broker's own order
     */
    private final AccountNumberField accountNumber = new AccountNumberField();

    /**
     * Type of order. BOARD_LOT_IN_TR (20000) must have BookType 1 or 11 or 12
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * Whether the order is a buy or a sell
     */
    private final BuySellField buySell = new BuySellField();

    /**
     * Quantity to be disclosed to the market
     */
    private final DisclosedVolField disclosedVol = new DisclosedVolField();

    /**
     * Disclosed volume remaining from the original disclosed volume after trades, zero when sent to the host
     */
    private final DisclosedVolRemainingField disclosedVolRemaining = new DisclosedVolRemainingField();

    /**
     * Quantity remaining from the original quantity after trades
     */
    private final TotalVolRemainingField totalVolRemaining = new TotalVolRemainingField();

    /**
     * Quantity of the order
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Quantity filled today
     */
    private final VolumeFilledTodayField volumeFilledToday = new VolumeFilledTodayField();

    /**
     * Price of the order, in paise
     */
    private final PriceField price = new PriceField();

    /**
     * Time the order entered the system, seconds from midnight January 1 1980; zero in an order entry request
     */
    private final EntryDateTimeField entryDateTime = new EntryDateTimeField();

    /**
     * Time the order was last modified, seconds from midnight January 1 1980; zero in an order entry request
     */
    private final LastModifiedField lastModified = new LastModifiedField();

    /**
     * Attributes of the order
     */
    private final StOrderFlagsField stOrderFlags = new StOrderFlagsField();

    /**
     * Branch Id of the trading member
     */
    private final BranchIdField branchId = new BranchIdField();

    /**
     * Id of the user. Accepts only numbers; zero for a close out order
     */
    private final SecondUserIdField secondUserId = new SecondUserIdField();

    /**
     * Trading member Id
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * Whether the security is suspended; blank in an order entry request
     */
    private final SuspendedField suspended = new SuspendedField();

    /**
     * Id of the participant responsible for settling the trades through the custodians; defaults to the broker code
     */
    private final SettlorField settlor = new SettlorField();

    /**
     * Whether the order is a client's (1), the broker's own (2) or a warehousing order (4)
     */
    private final ProClientField proClient = new ProClientField();

    /**
     * Settlement type: '0' T+0 or '1' T+1. Zero when sent to the host
     */
    private final SettlementTypeField settlementType = new SettlementTypeField();

    /**
     * Fifteen digit unique identifier for the products deployed, as Exchange circular 16519 of December 14, 2010 prescribes
     */
    private final NnfFieldField nnfField = new NnfFieldField();

    /**
     * Transaction Id of the order
     */
    private final TransactionIdField transactionId = new TransactionIdField();

    /**
     * Time stamped at the matching engine in the trading system, in nanoseconds from 01-Jan-1980 00:00:00
     */
    private final TimestampField timestampField = new TimestampField();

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
    private final List<Field> fields = Stream.of(List.<Field>of(logTime), List.<Field>of(userId), List.<Field>of(errorCode), List.<Field>of(timeStamp1), List.<Field>of(timeStamp2), List.<Field>of(modifiedCancelledBy), List.<Field>of(reasonCode), secInfo.fields(), List.<Field>of(orderNumber), List.<Field>of(accountNumber), List.<Field>of(bookType), List.<Field>of(buySell), List.<Field>of(disclosedVol), List.<Field>of(disclosedVolRemaining), List.<Field>of(totalVolRemaining), List.<Field>of(volume), List.<Field>of(volumeFilledToday), List.<Field>of(price), List.<Field>of(entryDateTime), List.<Field>of(lastModified), List.<Field>of(stOrderFlags), List.<Field>of(branchId), List.<Field>of(secondUserId), List.<Field>of(brokerId), List.<Field>of(suspended), List.<Field>of(settlor), List.<Field>of(proClient), List.<Field>of(settlementType), List.<Field>of(nnfField), List.<Field>of(transactionId), List.<Field>of(timestampField), List.<Field>of(pan), List.<Field>of(algoId), List.<Field>of(lastActivityReference)).flatMap(List::stream).toList();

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
     * Type of error, zero while sending to the host
     *
     * @return the ErrorCode field
     */
    public ErrorCodeField errorCode() {
        return errorCode;
    }

    /**
     * Time the message arrives at the trading system host
     *
     * @return the TimeStamp1 field
     */
    public TimeStamp1Field timeStamp1() {
        return timeStamp1;
    }

    /**
     * Number of the machine the packet is coming from
     *
     * @return the TimeStamp2 field
     */
    public TimeStamp2Field timeStamp2() {
        return timeStamp2;
    }

    /**
     * Who modified or cancelled the order: 'T' Trader, 'B' Branch Manager, 'M' Corporate Manager or 'C' Exchange
     *
     * @return the ModifiedCancelledBy field
     */
    public ModifiedCancelledByField modifiedCancelledBy() {
        return modifiedCancelledBy;
    }

    /**
     * Reason an order request was rejected or an order frozen, zero when sent to the host
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
    }

    /**
     * Order number the trading system assigned
     *
     * @return the OrderNumber field
     */
    public OrderNumberField orderNumber() {
        return orderNumber;
    }

    /**
     * Trader account number for an order on behalf of a trader, or the broker code for a broker's own order
     *
     * @return the AccountNumber field
     */
    public AccountNumberField accountNumber() {
        return accountNumber;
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
     * Whether the order is a buy or a sell
     *
     * @return the BuySell field
     */
    public BuySellField buySell() {
        return buySell;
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
     * Disclosed volume remaining from the original disclosed volume after trades, zero when sent to the host
     *
     * @return the DisclosedVolRemaining field
     */
    public DisclosedVolRemainingField disclosedVolRemaining() {
        return disclosedVolRemaining;
    }

    /**
     * Quantity remaining from the original quantity after trades
     *
     * @return the TotalVolRemaining field
     */
    public TotalVolRemainingField totalVolRemaining() {
        return totalVolRemaining;
    }

    /**
     * Quantity of the order
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Quantity filled today
     *
     * @return the VolumeFilledToday field
     */
    public VolumeFilledTodayField volumeFilledToday() {
        return volumeFilledToday;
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
     * Time the order entered the system, seconds from midnight January 1 1980; zero in an order entry request
     *
     * @return the EntryDateTime field
     */
    public EntryDateTimeField entryDateTime() {
        return entryDateTime;
    }

    /**
     * Time the order was last modified, seconds from midnight January 1 1980; zero in an order entry request
     *
     * @return the LastModified field
     */
    public LastModifiedField lastModified() {
        return lastModified;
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
     * Branch Id of the trading member
     *
     * @return the BranchId field
     */
    public BranchIdField branchId() {
        return branchId;
    }

    /**
     * Id of the user. Accepts only numbers; zero for a close out order
     *
     * @return the SecondUserId field
     */
    public SecondUserIdField secondUserId() {
        return secondUserId;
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
     * Whether the security is suspended; blank in an order entry request
     *
     * @return the Suspended field
     */
    public SuspendedField suspended() {
        return suspended;
    }

    /**
     * Id of the participant responsible for settling the trades through the custodians; defaults to the broker code
     *
     * @return the Settlor field
     */
    public SettlorField settlor() {
        return settlor;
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
     * Settlement type: '0' T+0 or '1' T+1. Zero when sent to the host
     *
     * @return the SettlementType field
     */
    public SettlementTypeField settlementType() {
        return settlementType;
    }

    /**
     * Fifteen digit unique identifier for the products deployed, as Exchange circular 16519 of December 14, 2010 prescribes
     *
     * @return the NnfField field
     */
    public NnfFieldField nnfField() {
        return nnfField;
    }

    /**
     * Transaction Id of the order
     *
     * @return the TransactionId field
     */
    public TransactionIdField transactionId() {
        return transactionId;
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
        if (!errorCode.parse(data, cursor)) {
            return false;
        }
        cursor += ErrorCodeField.BYTE_LENGTH;
        if (!timeStamp1.parse(data, cursor)) {
            return false;
        }
        cursor += TimeStamp1Field.BYTE_LENGTH;
        if (!timeStamp2.parse(data, cursor)) {
            return false;
        }
        cursor += TimeStamp2Field.BYTE_LENGTH;
        if (!modifiedCancelledBy.parse(data, cursor)) {
            return false;
        }
        cursor += ModifiedCancelledByField.BYTE_LENGTH;
        if (!reasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonCodeField.BYTE_LENGTH;
        if (!secInfo.parseFrom(data, cursor, end - 180)) {
            return false;
        }
        cursor += secInfo.byteLength();
        if (!orderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += OrderNumberField.BYTE_LENGTH;
        if (!accountNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AccountNumberField.BYTE_LENGTH;
        if (!bookType.parse(data, cursor)) {
            return false;
        }
        cursor += BookTypeField.BYTE_LENGTH;
        if (!buySell.parse(data, cursor)) {
            return false;
        }
        cursor += BuySellField.BYTE_LENGTH;
        if (!disclosedVol.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolField.BYTE_LENGTH;
        if (!disclosedVolRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolRemainingField.BYTE_LENGTH;
        if (!totalVolRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolRemainingField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!volumeFilledToday.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeFilledTodayField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!entryDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += EntryDateTimeField.BYTE_LENGTH;
        if (!lastModified.parse(data, cursor)) {
            return false;
        }
        cursor += LastModifiedField.BYTE_LENGTH;
        if (!stOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += StOrderFlagsField.BYTE_LENGTH;
        if (!branchId.parse(data, cursor)) {
            return false;
        }
        cursor += BranchIdField.BYTE_LENGTH;
        if (!secondUserId.parse(data, cursor)) {
            return false;
        }
        cursor += SecondUserIdField.BYTE_LENGTH;
        if (!brokerId.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerIdField.BYTE_LENGTH;
        if (!suspended.parse(data, cursor)) {
            return false;
        }
        cursor += SuspendedField.BYTE_LENGTH;
        if (!settlor.parse(data, cursor)) {
            return false;
        }
        cursor += SettlorField.BYTE_LENGTH;
        if (!proClient.parse(data, cursor)) {
            return false;
        }
        cursor += ProClientField.BYTE_LENGTH;
        if (!settlementType.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementTypeField.BYTE_LENGTH;
        if (!nnfField.parse(data, cursor)) {
            return false;
        }
        cursor += NnfFieldField.BYTE_LENGTH;
        if (!transactionId.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionIdField.BYTE_LENGTH;
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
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
        cursor = errorCode.encode(data, cursor);
        cursor = timeStamp1.encode(data, cursor);
        cursor = timeStamp2.encode(data, cursor);
        cursor = modifiedCancelledBy.encode(data, cursor);
        cursor = reasonCode.encode(data, cursor);
        cursor = secInfo.encode(data, cursor);
        cursor = orderNumber.encode(data, cursor);
        cursor = accountNumber.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = buySell.encode(data, cursor);
        cursor = disclosedVol.encode(data, cursor);
        cursor = disclosedVolRemaining.encode(data, cursor);
        cursor = totalVolRemaining.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = volumeFilledToday.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = entryDateTime.encode(data, cursor);
        cursor = lastModified.encode(data, cursor);
        cursor = stOrderFlags.encode(data, cursor);
        cursor = branchId.encode(data, cursor);
        cursor = secondUserId.encode(data, cursor);
        cursor = brokerId.encode(data, cursor);
        cursor = suspended.encode(data, cursor);
        cursor = settlor.encode(data, cursor);
        cursor = proClient.encode(data, cursor);
        cursor = settlementType.encode(data, cursor);
        cursor = nnfField.encode(data, cursor);
        cursor = transactionId.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = pan.encode(data, cursor);
        cursor = algoId.encode(data, cursor);
        if (buffer != null && buffer.length >= 154) {
            System.arraycopy(buffer, 152, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = lastActivityReference.encode(data, cursor);
        if (buffer != null && buffer.length >= 214) {
            System.arraycopy(buffer, 162, data, cursor, 52); // padding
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
            case "ErrorCode" -> Optional.of(errorCode);
            case "TimeStamp1" -> Optional.of(timeStamp1);
            case "TimeStamp2" -> Optional.of(timeStamp2);
            case "ModifiedCancelledBy" -> Optional.of(modifiedCancelledBy);
            case "ReasonCode" -> Optional.of(reasonCode);
            case "OrderNumber" -> Optional.of(orderNumber);
            case "AccountNumber" -> Optional.of(accountNumber);
            case "BookType" -> Optional.of(bookType);
            case "BuySell" -> Optional.of(buySell);
            case "DisclosedVol" -> Optional.of(disclosedVol);
            case "DisclosedVolRemaining" -> Optional.of(disclosedVolRemaining);
            case "TotalVolRemaining" -> Optional.of(totalVolRemaining);
            case "Volume" -> Optional.of(volume);
            case "VolumeFilledToday" -> Optional.of(volumeFilledToday);
            case "Price" -> Optional.of(price);
            case "EntryDateTime" -> Optional.of(entryDateTime);
            case "LastModified" -> Optional.of(lastModified);
            case "StOrderFlags" -> Optional.of(stOrderFlags);
            case "BranchId" -> Optional.of(branchId);
            case "SecondUserId" -> Optional.of(secondUserId);
            case "BrokerId" -> Optional.of(brokerId);
            case "Suspended" -> Optional.of(suspended);
            case "Settlor" -> Optional.of(settlor);
            case "ProClient" -> Optional.of(proClient);
            case "SettlementType" -> Optional.of(settlementType);
            case "NnfField" -> Optional.of(nnfField);
            case "TransactionId" -> Optional.of(transactionId);
            case "Timestamp" -> Optional.of(timestampField);
            case "Pan" -> Optional.of(pan);
            case "AlgoId" -> Optional.of(algoId);
            case "LastActivityReference" -> Optional.of(lastActivityReference);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderModifyCancelResponseTrimmedMessage message)) {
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
        if (!(other instanceof OrderModifyCancelResponseTrimmedMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
