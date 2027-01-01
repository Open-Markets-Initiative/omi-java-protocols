package omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.AccountNumberField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.AdditionalOrderFlagsField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.AlgoIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.BookTypeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.BranchIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.BrokerIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.BuySellIndicatorField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.CloseoutFlagField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.DisclosedVolumeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.DisclosedVolumeRemainingField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.EntryDateTimeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.ErrorCodeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.LastActivityReferenceField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.LastModifiedField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.LogTimeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.ModifiedCancelledByField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.NnfFieldField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.OpenCloseField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.OrderNumberField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.PanField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.PriceField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.ProClientIndicatorField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.ReasonCodeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.SettlorField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.StOrderFlagsField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.Timestamp1LongLongField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.Timestamp2CharField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.TimestampField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.TokenNoField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.TotalVolumeRemainingField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.TraderIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.UserIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.VolumeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.VolumeFilledTodayField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.structs.ContractDescTr;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.types.Message;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.types.PrintOptions;

/**
 * Represents the OrderConfirmationTrimmedMessage message from the OrderEntry protocol.
 *
 * <p>Trimmed order, modification and cancellation confirmations</p>
 */
public final class OrderConfirmationTrimmedMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 238;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Confirmation Trimmed Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 53, 1, 141, 1, 142, 4, 176, 2, 186, 52 };

    /**
     * Time the record was logged
     */
    private final LogTimeField logTime = new LogTimeField();

    /**
     * Id of the user signing on
     */
    private final UserIdField userId = new UserIdField();

    /**
     * Error code of the record
     */
    private final ErrorCodeField errorCode = new ErrorCodeField();

    /**
     * Time the message arrived at the host
     */
    private final Timestamp1LongLongField timestamp1LongLong = new Timestamp1LongLongField();

    /**
     * Number of the machine the packet came from
     */
    private final Timestamp2CharField timestamp2Char = new Timestamp2CharField();

    /**
     * Who modified or cancelled the order
     */
    private final ModifiedCancelledByField modifiedCancelledBy = new ModifiedCancelledByField();

    /**
     * Reason the give up was rejected
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * Token number of the contract the order was placed for
     */
    private final TokenNoField tokenNo = new TokenNoField();

    /**
     * Whether the broker is in closeout status
     */
    private final CloseoutFlagField closeoutFlag = new CloseoutFlagField();

    /**
     * Order number of the order being modified
     */
    private final OrderNumberField orderNumber = new OrderNumberField();

    /**
     * Account number the order is for
     */
    private final AccountNumberField accountNumber = new AccountNumberField();

    /**
     * Book the order belonged to
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * Whether the order is a buy or a sell
     */
    private final BuySellIndicatorField buySellIndicator = new BuySellIndicatorField();

    /**
     * Quantity disclosed to the market
     */
    private final DisclosedVolumeField disclosedVolume = new DisclosedVolumeField();

    /**
     * Disclosed quantity still outstanding
     */
    private final DisclosedVolumeRemainingField disclosedVolumeRemaining = new DisclosedVolumeRemainingField();

    /**
     * Total quantity still outstanding
     */
    private final TotalVolumeRemainingField totalVolumeRemaining = new TotalVolumeRemainingField();

    /**
     * Quantity of the order
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Quantity traded today
     */
    private final VolumeFilledTodayField volumeFilledToday = new VolumeFilledTodayField();

    /**
     * New price of the order
     */
    private final PriceField price = new PriceField();

    /**
     * Time the order entered the system
     */
    private final EntryDateTimeField entryDateTime = new EntryDateTimeField();

    /**
     * Time the order was last modified
     */
    private final LastModifiedField lastModified = new LastModifiedField();

    /**
     * Terms attached to the order
     */
    private final StOrderFlagsField stOrderFlags = new StOrderFlagsField();

    /**
     * Branch Id of the trading member
     */
    private final BranchIdField branchId = new BranchIdField();

    /**
     * Trader Id of the connected user
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Trading member Id
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * Whether the trade opens or closes a position
     */
    private final OpenCloseField openClose = new OpenCloseField();

    /**
     * Settlor of the order
     */
    private final SettlorField settlor = new SettlorField();

    /**
     * Whether the order is proprietary or for a client
     */
    private final ProClientIndicatorField proClientIndicator = new ProClientIndicatorField();

    /**
     * Further terms attached to the order
     */
    private final AdditionalOrderFlagsField additionalOrderFlags = new AdditionalOrderFlagsField();

    /**
     * Non Neat front end identifier supplied by the member
     */
    private final NnfFieldField nnfField = new NnfFieldField();

    /**
     * Time the record was generated
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Permanent account number
     */
    private final PanField pan = new PanField();

    /**
     * Identifier of the algorithm that generated the order
     */
    private final AlgoIdField algoId = new AlgoIdField();

    /**
     * Reference of the last activity on the order
     */
    private final LastActivityReferenceField lastActivityReference = new LastActivityReferenceField();

    /**
     * CONTRACT_DESC_TR
     */
    private final ContractDescTr contractDescTr = new ContractDescTr();

    /**
     * Number of days a good till date order remains, from two to the maximum the market allows
     */
    private final GoodTillDate goodTillDate = new GoodTillDate();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(logTime), List.<Field>of(userId), List.<Field>of(errorCode), List.<Field>of(timestamp1LongLong), List.<Field>of(timestamp2Char), List.<Field>of(modifiedCancelledBy), List.<Field>of(reasonCode), List.<Field>of(tokenNo), contractDescTr.fields(), List.<Field>of(closeoutFlag), List.<Field>of(orderNumber), List.<Field>of(accountNumber), List.<Field>of(bookType), List.<Field>of(buySellIndicator), List.<Field>of(disclosedVolume), List.<Field>of(disclosedVolumeRemaining), List.<Field>of(totalVolumeRemaining), List.<Field>of(volume), List.<Field>of(volumeFilledToday), List.<Field>of(price), List.<Field>of(entryDateTime), List.<Field>of(lastModified), List.<Field>of(stOrderFlags), List.<Field>of(branchId), List.<Field>of(traderId), List.<Field>of(brokerId), List.<Field>of(openClose), List.<Field>of(settlor), List.<Field>of(proClientIndicator), List.<Field>of(additionalOrderFlags), List.<Field>of(nnfField), List.<Field>of(timestampField), List.<Field>of(pan), List.<Field>of(algoId), List.<Field>of(lastActivityReference)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time the record was logged
     *
     * @return the LogTime field
     */
    public LogTimeField logTime() {
        return logTime;
    }

    /**
     * Id of the user signing on
     *
     * @return the UserId field
     */
    public UserIdField userId() {
        return userId;
    }

    /**
     * Error code of the record
     *
     * @return the ErrorCode field
     */
    public ErrorCodeField errorCode() {
        return errorCode;
    }

    /**
     * Time the message arrived at the host
     *
     * @return the Timestamp1LongLong field
     */
    public Timestamp1LongLongField timestamp1LongLong() {
        return timestamp1LongLong;
    }

    /**
     * Number of the machine the packet came from
     *
     * @return the Timestamp2Char field
     */
    public Timestamp2CharField timestamp2Char() {
        return timestamp2Char;
    }

    /**
     * Who modified or cancelled the order
     *
     * @return the ModifiedCancelledBy field
     */
    public ModifiedCancelledByField modifiedCancelledBy() {
        return modifiedCancelledBy;
    }

    /**
     * Reason the give up was rejected
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
    }

    /**
     * Token number of the contract the order was placed for
     *
     * @return the TokenNo field
     */
    public TokenNoField tokenNo() {
        return tokenNo;
    }

    /**
     * Whether the broker is in closeout status
     *
     * @return the CloseoutFlag field
     */
    public CloseoutFlagField closeoutFlag() {
        return closeoutFlag;
    }

    /**
     * Order number of the order being modified
     *
     * @return the OrderNumber field
     */
    public OrderNumberField orderNumber() {
        return orderNumber;
    }

    /**
     * Account number the order is for
     *
     * @return the AccountNumber field
     */
    public AccountNumberField accountNumber() {
        return accountNumber;
    }

    /**
     * Book the order belonged to
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
    }

    /**
     * Whether the order is a buy or a sell
     *
     * @return the BuySellIndicator field
     */
    public BuySellIndicatorField buySellIndicator() {
        return buySellIndicator;
    }

    /**
     * Quantity disclosed to the market
     *
     * @return the DisclosedVolume field
     */
    public DisclosedVolumeField disclosedVolume() {
        return disclosedVolume;
    }

    /**
     * Disclosed quantity still outstanding
     *
     * @return the DisclosedVolumeRemaining field
     */
    public DisclosedVolumeRemainingField disclosedVolumeRemaining() {
        return disclosedVolumeRemaining;
    }

    /**
     * Total quantity still outstanding
     *
     * @return the TotalVolumeRemaining field
     */
    public TotalVolumeRemainingField totalVolumeRemaining() {
        return totalVolumeRemaining;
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
     * Quantity traded today
     *
     * @return the VolumeFilledToday field
     */
    public VolumeFilledTodayField volumeFilledToday() {
        return volumeFilledToday;
    }

    /**
     * New price of the order
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Time the order entered the system
     *
     * @return the EntryDateTime field
     */
    public EntryDateTimeField entryDateTime() {
        return entryDateTime;
    }

    /**
     * Time the order was last modified
     *
     * @return the LastModified field
     */
    public LastModifiedField lastModified() {
        return lastModified;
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
     * Branch Id of the trading member
     *
     * @return the BranchId field
     */
    public BranchIdField branchId() {
        return branchId;
    }

    /**
     * Trader Id of the connected user
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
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
     * Whether the trade opens or closes a position
     *
     * @return the OpenClose field
     */
    public OpenCloseField openClose() {
        return openClose;
    }

    /**
     * Settlor of the order
     *
     * @return the Settlor field
     */
    public SettlorField settlor() {
        return settlor;
    }

    /**
     * Whether the order is proprietary or for a client
     *
     * @return the ProClientIndicator field
     */
    public ProClientIndicatorField proClientIndicator() {
        return proClientIndicator;
    }

    /**
     * Further terms attached to the order
     *
     * @return the AdditionalOrderFlags field
     */
    public AdditionalOrderFlagsField additionalOrderFlags() {
        return additionalOrderFlags;
    }

    /**
     * Non Neat front end identifier supplied by the member
     *
     * @return the NnfField field
     */
    public NnfFieldField nnfField() {
        return nnfField;
    }

    /**
     * Time the record was generated
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Permanent account number
     *
     * @return the Pan field
     */
    public PanField pan() {
        return pan;
    }

    /**
     * Identifier of the algorithm that generated the order
     *
     * @return the AlgoId field
     */
    public AlgoIdField algoId() {
        return algoId;
    }

    /**
     * Reference of the last activity on the order
     *
     * @return the LastActivityReference field
     */
    public LastActivityReferenceField lastActivityReference() {
        return lastActivityReference;
    }

    /**
     * CONTRACT_DESC_TR
     *
     * @return the ContractDescTr record
     */
    public ContractDescTr contractDescTr() {
        return contractDescTr;
    }

    /**
     * Number of days a good till date order remains, from two to the maximum the market allows
     *
     * @return the GoodTillDate record
     */
    public GoodTillDate goodTillDate() {
        return goodTillDate;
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
        if (!timestamp1LongLong.parse(data, cursor)) {
            return false;
        }
        cursor += Timestamp1LongLongField.BYTE_LENGTH;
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
        if (!tokenNo.parse(data, cursor)) {
            return false;
        }
        cursor += TokenNoField.BYTE_LENGTH;
        if (!contractDescTr.parseFrom(data, cursor, end - 186)) {
            return false;
        }
        cursor += contractDescTr.byteLength();
        if (!closeoutFlag.parse(data, cursor)) {
            return false;
        }
        cursor += CloseoutFlagField.BYTE_LENGTH;
        cursor += 1; // padding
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
        if (!buySellIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BuySellIndicatorField.BYTE_LENGTH;
        if (!disclosedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolumeField.BYTE_LENGTH;
        if (!disclosedVolumeRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolumeRemainingField.BYTE_LENGTH;
        if (!totalVolumeRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeRemainingField.BYTE_LENGTH;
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
        if (!goodTillDate.parseFrom(data, cursor, end - 134)) {
            return false;
        }
        cursor += goodTillDate.byteLength();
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
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!brokerId.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerIdField.BYTE_LENGTH;
        if (!openClose.parse(data, cursor)) {
            return false;
        }
        cursor += OpenCloseField.BYTE_LENGTH;
        if (!settlor.parse(data, cursor)) {
            return false;
        }
        cursor += SettlorField.BYTE_LENGTH;
        if (!proClientIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += ProClientIndicatorField.BYTE_LENGTH;
        if (!additionalOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalOrderFlagsField.BYTE_LENGTH;
        cursor += 5; // padding
        if (!nnfField.parse(data, cursor)) {
            return false;
        }
        cursor += NnfFieldField.BYTE_LENGTH;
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
        cursor = timestamp1LongLong.encode(data, cursor);
        cursor = timestamp2Char.encode(data, cursor);
        cursor = modifiedCancelledBy.encode(data, cursor);
        cursor = reasonCode.encode(data, cursor);
        cursor = tokenNo.encode(data, cursor);
        cursor = contractDescTr.encode(data, cursor);
        cursor = closeoutFlag.encode(data, cursor);
        if (buffer != null && buffer.length >= 54) {
            System.arraycopy(buffer, 53, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = orderNumber.encode(data, cursor);
        cursor = accountNumber.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = buySellIndicator.encode(data, cursor);
        cursor = disclosedVolume.encode(data, cursor);
        cursor = disclosedVolumeRemaining.encode(data, cursor);
        cursor = totalVolumeRemaining.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = volumeFilledToday.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = goodTillDate.encode(data, cursor);
        cursor = entryDateTime.encode(data, cursor);
        cursor = lastModified.encode(data, cursor);
        cursor = stOrderFlags.encode(data, cursor);
        cursor = branchId.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = brokerId.encode(data, cursor);
        cursor = openClose.encode(data, cursor);
        cursor = settlor.encode(data, cursor);
        cursor = proClientIndicator.encode(data, cursor);
        cursor = additionalOrderFlags.encode(data, cursor);
        if (buffer != null && buffer.length >= 146) {
            System.arraycopy(buffer, 141, data, cursor, 5); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 5, (byte) 0); // padding
        }
        cursor += 5;
        cursor = nnfField.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = pan.encode(data, cursor);
        cursor = algoId.encode(data, cursor);
        if (buffer != null && buffer.length >= 178) {
            System.arraycopy(buffer, 176, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = lastActivityReference.encode(data, cursor);
        if (buffer != null && buffer.length >= 238) {
            System.arraycopy(buffer, 186, data, cursor, 52); // padding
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
        contractDescTr.clear();
        goodTillDate.clear();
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
        return goodTillDate.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!goodTillDate.isValid()) {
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
            case "Timestamp1LongLong" -> Optional.of(timestamp1LongLong);
            case "Timestamp2Char" -> Optional.of(timestamp2Char);
            case "ModifiedCancelledBy" -> Optional.of(modifiedCancelledBy);
            case "ReasonCode" -> Optional.of(reasonCode);
            case "TokenNo" -> Optional.of(tokenNo);
            case "CloseoutFlag" -> Optional.of(closeoutFlag);
            case "OrderNumber" -> Optional.of(orderNumber);
            case "AccountNumber" -> Optional.of(accountNumber);
            case "BookType" -> Optional.of(bookType);
            case "BuySellIndicator" -> Optional.of(buySellIndicator);
            case "DisclosedVolume" -> Optional.of(disclosedVolume);
            case "DisclosedVolumeRemaining" -> Optional.of(disclosedVolumeRemaining);
            case "TotalVolumeRemaining" -> Optional.of(totalVolumeRemaining);
            case "Volume" -> Optional.of(volume);
            case "VolumeFilledToday" -> Optional.of(volumeFilledToday);
            case "Price" -> Optional.of(price);
            case "EntryDateTime" -> Optional.of(entryDateTime);
            case "LastModified" -> Optional.of(lastModified);
            case "StOrderFlags" -> Optional.of(stOrderFlags);
            case "BranchId" -> Optional.of(branchId);
            case "TraderId" -> Optional.of(traderId);
            case "BrokerId" -> Optional.of(brokerId);
            case "OpenClose" -> Optional.of(openClose);
            case "Settlor" -> Optional.of(settlor);
            case "ProClientIndicator" -> Optional.of(proClientIndicator);
            case "AdditionalOrderFlags" -> Optional.of(additionalOrderFlags);
            case "NnfField" -> Optional.of(nnfField);
            case "Timestamp" -> Optional.of(timestampField);
            case "Pan" -> Optional.of(pan);
            case "AlgoId" -> Optional.of(algoId);
            case "LastActivityReference" -> Optional.of(lastActivityReference);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderConfirmationTrimmedMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(goodTillDate.diffFields(message.goodTillDate));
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
            builder.append(", ");
            goodTillDate.toFormattedString(builder, options);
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
        goodTillDate.toFormattedString(builder, nested);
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
        if (!(other instanceof OrderConfirmationTrimmedMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && goodTillDate.equals(message.goodTillDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, goodTillDate);
    }
}
