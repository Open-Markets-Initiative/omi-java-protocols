package omi.nse.nsecm.orderentry.nnfdirect.v6_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.AccountNumberField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.AlgoIdField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.BookTypeField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.BranchIdField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.BrokerIdField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.BuySellField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.DisclosedVolField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.DisclosedVolRemainingField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.EntryDateTimeField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.ErrorCodeField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.LastActivityReferenceField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.LastModifiedField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.LogTimeField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.ModifiedCancelledByField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.NnfFieldField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.OrderNumberField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.PanField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.PriceField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.ProClientField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.ReasonCodeField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.SecondUserIdField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.SettlementTypeField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.SettlorField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.StOrderFlagsField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.SuspendedField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.TimeStampField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.Timestamp2CharField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.TimestampField2;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.TotalVolRemainingField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.TransactionCodeField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.TransactionIdField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.UserIdField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.VolumeField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.fields.VolumeFilledTodayField;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.structs.SecInfo;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.types.Field;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.types.Message;
import omi.nse.nsecm.orderentry.nnfdirect.v6_6.types.PrintOptions;

/**
 * Represents the OrderModifyCancelResponseTrimmedMessage message from the OrderEntry protocol.
 *
 * <p>Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error</p>
 */
public final class OrderModifyCancelResponseTrimmedMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 216;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Modify Cancel Response Trimmed Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 154, 2, 164, 52 };

    /**
     * The transaction code is ORDER_MOD_IN_TR (20040), TRIMMED_ORDER_MOD_ACK_IN (20402), ORDER_CANCEL_IN_TR (20070) or TRIMMED_ORDER_CANCEL_ACK_IN (20404)
     */
    private final TransactionCodeField transactionCode = new TransactionCodeField();

    /**
     * Time the message was logged, seconds from midnight January 1 1980
     */
    private final LogTimeField logTime = new LogTimeField();

    /**
     * This field should contain User ID of user/broker
     */
    private final UserIdField userId = new UserIdField();

    /**
     * Type of error, zero while sending to the host
     */
    private final ErrorCodeField errorCode = new ErrorCodeField();

    /**
     * Time the message arrives at the trading system host
     */
    private final TimeStampField timeStamp = new TimeStampField();

    /**
     * Reserved for the host
     */
    private final Timestamp2CharField timestamp2Char = new Timestamp2CharField();

    /**
     * Whether the order was modified or cancelled by the trader, the branch manager or the corporate manager
     */
    private final ModifiedCancelledByField modifiedCancelledBy = new ModifiedCancelledByField();

    /**
     * This field contains the reason code for a particular order request rejection or order being frozen
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * This field contains an Order Number assigned to the order
     */
    private final OrderNumberField orderNumber = new OrderNumberField();

    /**
     * If the order is entered on behalf of a trader, the trader account number should be specified in this field
     */
    private final AccountNumberField accountNumber = new AccountNumberField();

    /**
     * This field should contain the type of order
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * This field should specify whether the order is a buy or sell
     */
    private final BuySellField buySell = new BuySellField();

    /**
     * This field should specify the quantity that has to be disclosed to the market
     */
    private final DisclosedVolField disclosedVol = new DisclosedVolField();

    /**
     * This field contains the disclosed volume remaining from the original disclosed volume after trade(s)
     */
    private final DisclosedVolRemainingField disclosedVolRemaining = new DisclosedVolRemainingField();

    /**
     * This field specifies the total quantity remaining from the original quantity after trade(s)
     */
    private final TotalVolRemainingField totalVolRemaining = new TotalVolRemainingField();

    /**
     * This field should specify the quantity of the order placed
     */
    private final VolumeField volume = new VolumeField();

    /**
     * This field contains the total quantity traded in a day
     */
    private final VolumeFilledTodayField volumeFilledToday = new VolumeFilledTodayField();

    /**
     * This field should contain the price at which the order is placed
     */
    private final PriceField price = new PriceField();

    /**
     * This field should be set to zero while sending the order entry request
     */
    private final EntryDateTimeField entryDateTime = new EntryDateTimeField();

    /**
     * If the order has been modified, this field contains the time when the order was last modified
     */
    private final LastModifiedField lastModified = new LastModifiedField();

    /**
     * Flags packed into 2 bytes
     */
    private final StOrderFlagsField stOrderFlags = new StOrderFlagsField();

    /**
     * This field should contain the Branch ID to which the broker belongs
     */
    private final BranchIdField branchId = new BranchIdField();

    /**
     * Id of the user
     */
    private final SecondUserIdField secondUserId = new SecondUserIdField();

    /**
     * This field should contain the trading member ID
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * This field specifies whether the security is suspended or not
     */
    private final SuspendedField suspended = new SuspendedField();

    /**
     * This field contains the ID of the participants who are responsible for settling the trades through the custodians
     */
    private final SettlorField settlor = new SettlorField();

    /**
     * This field should contain one of the following values based on the order entering is on behalf of the broker or a trader
     */
    private final ProClientField proClient = new ProClientField();

    /**
     * This field contains the settlement type
     */
    private final SettlementTypeField settlementType = new SettlementTypeField();

    /**
     * This field should contain a 15 digit a unique identifier for various products deployed as per Exchange circular download ref no
     */
    private final NnfFieldField nnfField = new NnfFieldField();

    /**
     * Transaction Id of the order
     */
    private final TransactionIdField transactionId = new TransactionIdField();

    /**
     * Time stamped at the matching engine, in nanoseconds from January 1 1980 for the transaction codes the appendix lists
     */
    private final TimestampField2 timestampField = new TimestampField2();

    /**
     * This field shall contain the PAN (Permanent Account Number / PAN_EXEMPT) - This field shall be mandatory for all orders (client / participant / PRO orders)
     */
    private final PanField pan = new PanField();

    /**
     * For Algo order this field shall contain the Algo ID issued by the exchange
     */
    private final AlgoIdField algoId = new AlgoIdField();

    /**
     * This field should be set to zero while sending the order entry request
     */
    private final LastActivityReferenceField lastActivityReference = new LastActivityReferenceField();

    /**
     * SEC_INFO
     */
    private final SecInfo secInfo = new SecInfo();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(transactionCode), List.<Field>of(logTime), List.<Field>of(userId), List.<Field>of(errorCode), List.<Field>of(timeStamp), List.<Field>of(timestamp2Char), List.<Field>of(modifiedCancelledBy), List.<Field>of(reasonCode), secInfo.fields(), List.<Field>of(orderNumber), List.<Field>of(accountNumber), List.<Field>of(bookType), List.<Field>of(buySell), List.<Field>of(disclosedVol), List.<Field>of(disclosedVolRemaining), List.<Field>of(totalVolRemaining), List.<Field>of(volume), List.<Field>of(volumeFilledToday), List.<Field>of(price), List.<Field>of(entryDateTime), List.<Field>of(lastModified), List.<Field>of(stOrderFlags), List.<Field>of(branchId), List.<Field>of(secondUserId), List.<Field>of(brokerId), List.<Field>of(suspended), List.<Field>of(settlor), List.<Field>of(proClient), List.<Field>of(settlementType), List.<Field>of(nnfField), List.<Field>of(transactionId), List.<Field>of(timestampField), List.<Field>of(pan), List.<Field>of(algoId), List.<Field>of(lastActivityReference)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * The transaction code is ORDER_MOD_IN_TR (20040), TRIMMED_ORDER_MOD_ACK_IN (20402), ORDER_CANCEL_IN_TR (20070) or TRIMMED_ORDER_CANCEL_ACK_IN (20404)
     *
     * @return the TransactionCode field
     */
    public TransactionCodeField transactionCode() {
        return transactionCode;
    }

    /**
     * Time the message was logged, seconds from midnight January 1 1980
     *
     * @return the LogTime field
     */
    public LogTimeField logTime() {
        return logTime;
    }

    /**
     * This field should contain User ID of user/broker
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
     * @return the TimeStamp field
     */
    public TimeStampField timeStamp() {
        return timeStamp;
    }

    /**
     * Reserved for the host
     *
     * @return the Timestamp2Char field
     */
    public Timestamp2CharField timestamp2Char() {
        return timestamp2Char;
    }

    /**
     * Whether the order was modified or cancelled by the trader, the branch manager or the corporate manager
     *
     * @return the ModifiedCancelledBy field
     */
    public ModifiedCancelledByField modifiedCancelledBy() {
        return modifiedCancelledBy;
    }

    /**
     * This field contains the reason code for a particular order request rejection or order being frozen
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
    }

    /**
     * This field contains an Order Number assigned to the order
     *
     * @return the OrderNumber field
     */
    public OrderNumberField orderNumber() {
        return orderNumber;
    }

    /**
     * If the order is entered on behalf of a trader, the trader account number should be specified in this field
     *
     * @return the AccountNumber field
     */
    public AccountNumberField accountNumber() {
        return accountNumber;
    }

    /**
     * This field should contain the type of order
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
    }

    /**
     * This field should specify whether the order is a buy or sell
     *
     * @return the BuySell field
     */
    public BuySellField buySell() {
        return buySell;
    }

    /**
     * This field should specify the quantity that has to be disclosed to the market
     *
     * @return the DisclosedVol field
     */
    public DisclosedVolField disclosedVol() {
        return disclosedVol;
    }

    /**
     * This field contains the disclosed volume remaining from the original disclosed volume after trade(s)
     *
     * @return the DisclosedVolRemaining field
     */
    public DisclosedVolRemainingField disclosedVolRemaining() {
        return disclosedVolRemaining;
    }

    /**
     * This field specifies the total quantity remaining from the original quantity after trade(s)
     *
     * @return the TotalVolRemaining field
     */
    public TotalVolRemainingField totalVolRemaining() {
        return totalVolRemaining;
    }

    /**
     * This field should specify the quantity of the order placed
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * This field contains the total quantity traded in a day
     *
     * @return the VolumeFilledToday field
     */
    public VolumeFilledTodayField volumeFilledToday() {
        return volumeFilledToday;
    }

    /**
     * This field should contain the price at which the order is placed
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * This field should be set to zero while sending the order entry request
     *
     * @return the EntryDateTime field
     */
    public EntryDateTimeField entryDateTime() {
        return entryDateTime;
    }

    /**
     * If the order has been modified, this field contains the time when the order was last modified
     *
     * @return the LastModified field
     */
    public LastModifiedField lastModified() {
        return lastModified;
    }

    /**
     * Flags packed into 2 bytes
     *
     * @return the StOrderFlags field
     */
    public StOrderFlagsField stOrderFlags() {
        return stOrderFlags;
    }

    /**
     * This field should contain the Branch ID to which the broker belongs
     *
     * @return the BranchId field
     */
    public BranchIdField branchId() {
        return branchId;
    }

    /**
     * Id of the user
     *
     * @return the SecondUserId field
     */
    public SecondUserIdField secondUserId() {
        return secondUserId;
    }

    /**
     * This field should contain the trading member ID
     *
     * @return the BrokerId field
     */
    public BrokerIdField brokerId() {
        return brokerId;
    }

    /**
     * This field specifies whether the security is suspended or not
     *
     * @return the Suspended field
     */
    public SuspendedField suspended() {
        return suspended;
    }

    /**
     * This field contains the ID of the participants who are responsible for settling the trades through the custodians
     *
     * @return the Settlor field
     */
    public SettlorField settlor() {
        return settlor;
    }

    /**
     * This field should contain one of the following values based on the order entering is on behalf of the broker or a trader
     *
     * @return the ProClient field
     */
    public ProClientField proClient() {
        return proClient;
    }

    /**
     * This field contains the settlement type
     *
     * @return the SettlementType field
     */
    public SettlementTypeField settlementType() {
        return settlementType;
    }

    /**
     * This field should contain a 15 digit a unique identifier for various products deployed as per Exchange circular download ref no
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
     * Time stamped at the matching engine, in nanoseconds from January 1 1980 for the transaction codes the appendix lists
     *
     * @return the Timestamp field
     */
    public TimestampField2 timestampField() {
        return timestampField;
    }

    /**
     * This field shall contain the PAN (Permanent Account Number / PAN_EXEMPT) - This field shall be mandatory for all orders (client / participant / PRO orders)
     *
     * @return the Pan field
     */
    public PanField pan() {
        return pan;
    }

    /**
     * For Algo order this field shall contain the Algo ID issued by the exchange
     *
     * @return the AlgoId field
     */
    public AlgoIdField algoId() {
        return algoId;
    }

    /**
     * This field should be set to zero while sending the order entry request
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
        if (!transactionCode.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionCodeField.BYTE_LENGTH;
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
        if (!timeStamp.parse(data, cursor)) {
            return false;
        }
        cursor += TimeStampField.BYTE_LENGTH;
        if (!timestamp2Char.parse(data, cursor)) {
            return false;
        }
        cursor += Timestamp2CharField.BYTE_LENGTH;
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
        cursor += TimestampField2.BYTE_LENGTH;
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
        cursor = transactionCode.encode(data, cursor);
        cursor = logTime.encode(data, cursor);
        cursor = userId.encode(data, cursor);
        cursor = errorCode.encode(data, cursor);
        cursor = timeStamp.encode(data, cursor);
        cursor = timestamp2Char.encode(data, cursor);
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
        if (buffer != null && buffer.length >= 156) {
            System.arraycopy(buffer, 154, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = lastActivityReference.encode(data, cursor);
        if (buffer != null && buffer.length >= 216) {
            System.arraycopy(buffer, 164, data, cursor, 52); // padding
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
            case "TransactionCode" -> Optional.of(transactionCode);
            case "LogTime" -> Optional.of(logTime);
            case "UserId" -> Optional.of(userId);
            case "ErrorCode" -> Optional.of(errorCode);
            case "TimeStamp" -> Optional.of(timeStamp);
            case "Timestamp2Char" -> Optional.of(timestamp2Char);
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
